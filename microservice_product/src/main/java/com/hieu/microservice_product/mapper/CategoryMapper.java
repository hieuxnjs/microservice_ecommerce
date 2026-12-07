package com.hieu.microservice_product.mapper;


import com.hieu.microservice_product.dto.request.CreateCategoryReq;
import com.hieu.microservice_product.dto.request.UpdateCategoryReq;
import com.hieu.microservice_product.dto.res.CategoryRes;
import com.hieu.microservice_product.entity.Category;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface CategoryMapper {
    Category fromCreate(CreateCategoryReq req);
    CategoryRes toRes(Category category);
    void update(UpdateCategoryReq req, @MappingTarget Category category);
}
