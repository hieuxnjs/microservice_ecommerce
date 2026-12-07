package com.hieu.microservice_product.service;

import com.hieu.microservice_product.dto.request.CreateCategoryReq;
import com.hieu.microservice_product.dto.request.UpdateCategoryReq;
import com.hieu.microservice_product.dto.res.CategoryRes;

import java.util.List;

public interface CategoryService {
    CategoryRes create(CreateCategoryReq req);
    CategoryRes getById(String id);
    List<CategoryRes> getAll();
    CategoryRes update(String id, UpdateCategoryReq req);
    void delete(String id);
}
