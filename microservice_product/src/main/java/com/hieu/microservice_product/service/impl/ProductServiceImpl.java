package com.hieu.microservice_product.service.impl;

import com.hieu.microservice_product.dto.request.CreateProductReq;
import com.hieu.microservice_product.dto.request.ProductFilter;
import com.hieu.microservice_product.dto.request.StockItemReq;
import com.hieu.microservice_product.dto.request.UpdateProductReq;
import com.hieu.microservice_product.dto.res.PageRes;
import com.hieu.microservice_product.dto.res.ProductRes;
import com.hieu.microservice_product.entity.Product;
import com.hieu.microservice_product.exception.ApplicationException;
import com.hieu.microservice_product.exception.ErrorCode;
import com.hieu.microservice_product.exception.LockAcquireException;
import com.hieu.microservice_product.kafka.event.OrderCreatedEvent;
import com.hieu.microservice_product.mapper.ProductMapper;
import com.hieu.microservice_product.repository.CategoryRepository;
import com.hieu.microservice_product.repository.ProductRepository;
import com.hieu.microservice_product.service.ProductService;
import com.hieu.microservice_product.service.spec.ProductSpec;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionTemplate;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ProductMapper productMapper;
    private final RedissonClient redissonClient;
    private final TransactionTemplate transactionTemplate;

    @Override
    @Transactional
    public ProductRes create(CreateProductReq req) {
        checkCategoryExists(req.getCategoryId());
        Product saved = productRepository.save(productMapper.fromCreateProductReq(req));
        return productMapper.toRes(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public ProductRes getById(String id) {
        return productMapper.toRes(findOrThrow(id));
    }

    @Override
    @Transactional(readOnly = true)
    public PageRes<ProductRes> search(String keyword, String categoryId, BigDecimal minPrice, BigDecimal maxPrice, Pageable pageable) {
        var spec = ProductSpec.filter(keyword, categoryId, minPrice, maxPrice);
        return PageRes.of(productRepository.findAll(spec, pageable).map(productMapper::toRes));
    }

    @Override
    @Transactional
    @CacheEvict(value = "products",allEntries = true)
    public ProductRes update(String id, UpdateProductReq req) {
        Product product = findOrThrow(id);
        checkCategoryExists(req.getCategoryId());
        productMapper.update(req, product);
        return productMapper.toRes(product);
    }

    @Override
    @Transactional
    public void delete(String id) {
        findOrThrow(id).setIsDeleted(true);
    }

    @Override
    @Cacheable(value = "products",key = "#productFilter.ids",condition = "#productFilter.ids != null")
    public List<Product> search(ProductFilter productFilter) {
        return productRepository.findByIdIn(productFilter.getIds());
    }

    private Product findOrThrow(String id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ApplicationException(ErrorCode.PRODUCT_NOT_FOUND));
    }

    private void checkCategoryExists(String categoryId) {
        if (!categoryRepository.existsById(categoryId))
            throw new ApplicationException(ErrorCode.CATEGORY_NOT_FOUND);
    }

    @Override
    public void lockStock(OrderCreatedEvent event) {

        // 1. Lấy productId sắp xếp
        List<String> sortedIds = event.getItems().stream()
                .map(OrderCreatedEvent.Item::getProductId)
                .distinct()
                .sorted()
                .toList();

        List<RLock> acquiredLocks = new ArrayList<>();
        try {
            // khoá riêng
            for (String productId : sortedIds) {
                RLock lock = redissonClient.getLock("lock:product:" + productId);

                if (!lock.tryLock(10,5, TimeUnit.SECONDS)) {
                    throw new LockAcquireException("Không lấy được khóa sản phẩm " + productId);
                }
//                Thread.sleep(4000);
                acquiredLocks.add(lock);
                log.info("Acquired Redis lock for: {}", productId);
            }

            // commit xong sẽ nhả khoá
            transactionTemplate.executeWithoutResult(status -> deductStock(event));

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new LockAcquireException("Bị ngắt khi chờ khóa");

        } finally {
            // nhả khoá theo thứ tự ngược lại
            for (int i = acquiredLocks.size() - 1; i >= 0; i--) {
                RLock lock = acquiredLocks.get(i);
                if (lock.isHeldByCurrentThread()) {
                    lock.unlock();
                }
            }
        }
    }

    // Trừ kho
    private void deductStock(OrderCreatedEvent event) {

        // gộp số lượng
        Map<String, Integer> quantityMap = new HashMap<>();
        for (OrderCreatedEvent.Item item : event.getItems()) {
            quantityMap.merge(item.getProductId(), item.getQuantity(), Integer::sum);
        }


        List<Product> products = productRepository.findAllById(quantityMap.keySet());


        if (products.size() != quantityMap.size()) {
            throw new ApplicationException(ErrorCode.PRODUCT_NOT_FOUND);
        }

        for (Product product : products) {
            if (product.getQuantityStock() < quantityMap.get(product.getId())) {
                throw new ApplicationException(ErrorCode.INSUFFICIENT_STOCK);
            }
        }

        for (Product product : products) {
            product.setQuantityStock(product.getQuantityStock() - quantityMap.get(product.getId()));
        }
    }

    @Override
    @Transactional
    public void reserveStock(List<StockItemReq> items) {

        List<String> productIds = items.stream()
                .map(StockItemReq::getProductId)
                .distinct()
                .toList();

        // khoá sản phẩm
        List<Product> products = productRepository.findAllByIdForUpdate(productIds);

        Map<String, Product> productMap = new HashMap<>();
        for (Product product : products) {
            productMap.put(product.getId(), product);
        }

        // kiểm tra số lượng
        for (StockItemReq item : items) {
            Product product = productMap.get(item.getProductId());
            // trừ tồn kho
            if (product == null || product.getQuantityStock() < item.getQuantity()) {
                throw new ApplicationException(ErrorCode.INSUFFICIENT_STOCK);
            }

            product.setQuantityStock(product.getQuantityStock() - item.getQuantity());
        }
    }

    @Override
    @Transactional
    public void releaseStock(List<StockItemReq> items) {
        for (StockItemReq item : items) {
            productRepository.increaseStock(item.getProductId(), item.getQuantity());
        }
    }
}
