package com.hieu.microservice_product.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
public class CreateCategoryReq implements Serializable {
    @NotBlank
    @Size(max = 100)
    private String name;

    private String parentId;
}
