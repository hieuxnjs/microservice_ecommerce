package com.hieu.microservice_product.service;

import com.hieu.microservice_product.dto.request.CreateProductReq;
import com.hieu.microservice_product.dto.request.ProductFilter;
import com.hieu.microservice_product.dto.request.StockItemReq;
import com.hieu.microservice_product.dto.request.UpdateProductReq;
import com.hieu.microservice_product.dto.res.PageRes;
import com.hieu.microservice_product.dto.res.ProductRes;
import com.hieu.microservice_product.entity.Product;
import com.hieu.microservice_product.kafka.event.OrderCreatedEvent;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.util.List;

public interface ProductService {

 ProductRes create(CreateProductReq req);
 ProductRes getById(String id);
 PageRes<ProductRes> search(String keyword, String categoryId, BigDecimal minPrice, BigDecimal maxPrice, Pageable pageable);
 ProductRes update(String id, UpdateProductReq req);
 void delete(String id);

  List<Product> search(ProductFilter productFilter);

 void reserveStock(List<StockItemReq> items);
 void releaseStock(List<StockItemReq> items);

 void lockStock(OrderCreatedEvent event);
}
