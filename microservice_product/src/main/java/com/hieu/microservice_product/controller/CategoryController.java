package com.hieu.microservice_product.controller;

import com.hieu.microservice_product.dto.request.CreateCategoryReq;
import com.hieu.microservice_product.dto.request.UpdateCategoryReq;
import com.hieu.microservice_product.dto.res.BaseRespone;
import com.hieu.microservice_product.dto.res.CategoryRes;
import com.hieu.microservice_product.service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/categories")
public class CategoryController {

    private final CategoryService categoryService;

    @PostMapping
    public ResponseEntity<BaseRespone<CategoryRes>> create(@RequestBody @Valid CreateCategoryReq req) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new BaseRespone<>(categoryService.create(req), "Success"));
    }

    @GetMapping
    public ResponseEntity<BaseRespone<List<CategoryRes>>> getAll() {
        return ResponseEntity.ok(new BaseRespone<>(categoryService.getAll(), "Success"));
    }

    @GetMapping("/{id}")
    public ResponseEntity<BaseRespone<CategoryRes>> getById(@PathVariable String id) {
        return ResponseEntity.ok(new BaseRespone<>(categoryService.getById(id), "Success"));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BaseRespone<CategoryRes>> update(@PathVariable String id,
                                                           @RequestBody @Valid UpdateCategoryReq req) {
        return ResponseEntity.ok(new BaseRespone<>(categoryService.update(id, req), "Success"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<BaseRespone<Void>> delete(@PathVariable String id) {
        categoryService.delete(id);
        return ResponseEntity.ok(BaseRespone.success(null));
    }
}
