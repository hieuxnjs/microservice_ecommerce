package com.hieu.microservice_product.controller;

import com.hieu.microservice_product.dto.request.CreateProductReq;
import com.hieu.microservice_product.dto.request.ProductFilter;
import com.hieu.microservice_product.dto.request.StockChangeReq;
import com.hieu.microservice_product.dto.request.UpdateProductReq;
import com.hieu.microservice_product.dto.res.BaseRespone;
import com.hieu.microservice_product.dto.res.PageRes;
import com.hieu.microservice_product.dto.res.ProductRes;
import com.hieu.microservice_product.entity.Product;
import com.hieu.microservice_product.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/products")
public class ProductController {

    private final ProductService productService;

    @PostMapping
    public ResponseEntity<BaseRespone<ProductRes>> create(@RequestBody @Valid CreateProductReq req) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new BaseRespone<>(productService.create(req), "Success"));
    }

    @GetMapping
    public ResponseEntity<BaseRespone<PageRes<ProductRes>>> search(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String categoryId,
            @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(required = false) BigDecimal maxPrice,
            @PageableDefault(size = 20, sort = "createdDate", direction = Sort.Direction.DESC)
            Pageable pageable) {
        return ResponseEntity.ok(new BaseRespone<>(
                productService.search(keyword, categoryId, minPrice, maxPrice, pageable), "Success"));
    }

    @GetMapping("/{id}")
    public ResponseEntity<BaseRespone<ProductRes>> getById(@PathVariable String id) {
        return ResponseEntity.ok(new BaseRespone<>(productService.getById(id), "Success"));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BaseRespone<ProductRes>> update(@PathVariable String id,
                                                          @RequestBody @Valid UpdateProductReq req) {
        return ResponseEntity.ok(new BaseRespone<>(productService.update(id, req), "Success"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<BaseRespone<Void>> delete(@PathVariable String id) {
        productService.delete(id);
        return ResponseEntity.ok(BaseRespone.success(null));
    }

    @PostMapping("/search")
    public ResponseEntity<BaseRespone<List<Product>>> search(@RequestBody ProductFilter productFilter){
        List<Product> products = productService.search(productFilter);
        return ResponseEntity.ok(new BaseRespone<>(products,"Success"));
    }

    @PostMapping("/reserve")
    public ResponseEntity<BaseRespone<Void>> reserve(@RequestBody @Valid StockChangeReq req) {
        productService.reserveStock(req.getItems());
        return ResponseEntity.ok(BaseRespone.success(null));
    }

    @PostMapping("/release")
    public ResponseEntity<BaseRespone<Void>> release(@RequestBody @Valid StockChangeReq req) {
        productService.releaseStock(req.getItems());
        return ResponseEntity.ok(BaseRespone.success(null));
    }
}
