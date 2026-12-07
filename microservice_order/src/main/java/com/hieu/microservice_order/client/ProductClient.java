package com.hieu.microservice_order.client;

import com.hieu.microservice_order.dto.clientDto.ProductDTO;
import com.hieu.microservice_order.dto.clientDto.ProductFilter;
import com.hieu.microservice_order.dto.request.StockChangeReq;

import java.util.List;

public interface ProductClient {

    List<ProductDTO> getProductsByIds(ProductFilter productFilter);
    void reserveStock(StockChangeReq req);
    void releaseStock(StockChangeReq req);
}
