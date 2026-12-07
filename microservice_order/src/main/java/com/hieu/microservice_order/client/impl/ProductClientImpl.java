package com.hieu.microservice_order.client.impl;

import com.hieu.microservice_order.client.ProductClient;
import com.hieu.microservice_order.dto.clientDto.ProductDTO;
import com.hieu.microservice_order.dto.clientDto.ProductFilter;
import com.hieu.microservice_order.dto.request.StockChangeReq;
import com.hieu.microservice_order.dto.respone.BaseRespone;
import com.hieu.microservice_order.exception.ApplicationException;
import com.hieu.microservice_order.exception.ErrorCode;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientRequestException;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ProductClientImpl implements ProductClient {

    private final WebClient productWebClient;

    @Override
    public List<ProductDTO> getProductsByIds(ProductFilter productFilter) {

        BaseRespone<List<ProductDTO>> respone = productWebClient
                .post()
                .uri("v1/products/search")
                .bodyValue(productFilter)
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference< BaseRespone<List<ProductDTO>>>() {
                })
                .block();

        if(respone == null|| respone.getData() == null){
            throw new ApplicationException(ErrorCode.PRODUCT_NOT_FOUND);
        }
        return respone.getData();
    }

    @Override
    public void reserveStock(StockChangeReq req) {
        try {
            productWebClient.post()
                    .uri("/v1/products/reserve")
                    .bodyValue(req)
                    .retrieve()
                    .toBodilessEntity()
                    .block();
        } catch (WebClientResponseException e) {

            if (e.getStatusCode().value() == 409) {
                throw new ApplicationException(ErrorCode.INSUFFICIENT_STOCK);
            }
            throw new ApplicationException(ErrorCode.PRODUCT_SERVICE_ERROR);
        } catch (WebClientRequestException e) {
            throw new ApplicationException(ErrorCode.PRODUCT_SERVICE_UNAVAILABLE);
        }
    }

    @Override
    public void releaseStock(StockChangeReq req) {
        productWebClient.post()
                .uri("/v1/products/release")
                .bodyValue(req)
                .retrieve()
                .toBodilessEntity()
                .block();
    }
}
