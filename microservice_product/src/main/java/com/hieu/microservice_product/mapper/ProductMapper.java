package com.hieu.microservice_product.mapper;

import com.hieu.microservice_product.dto.request.CreateProductReq;
import com.hieu.microservice_product.dto.request.UpdateProductReq;
import com.hieu.microservice_product.dto.res.ProductRes;
import com.hieu.microservice_product.entity.Product;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    Product fromCreateProductReq(CreateProductReq req);
    ProductRes toRes(Product product);
    void update(UpdateProductReq req, @MappingTarget Product product);
}
