package com.hieu.microservice_product.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
public enum ErrorCode {
    VALIDATION_ERROR(HttpStatus.BAD_REQUEST, "Dữ liệu không hợp lệ"),
    CATEGORY_INVALID_PARENT(HttpStatus.BAD_REQUEST, "Danh mục cha không hợp lệ"),
    CATEGORY_NOT_FOUND(HttpStatus.NOT_FOUND, "Không tìm thấy danh mục"),
    PRODUCT_NOT_FOUND(HttpStatus.NOT_FOUND, "Không tìm thấy sản phẩm"),
    CATEGORY_EXISTS(HttpStatus.CONFLICT, "Tên danh mục đã tồn tại"),
    CATEGORY_IN_USE(HttpStatus.CONFLICT, "Danh mục đang có sản phẩm hoặc danh mục con"),
    INVALID_REQUEST(HttpStatus.BAD_REQUEST, "Request không hợp lệ"),
    INSUFFICIENT_STOCK(HttpStatus.CONFLICT, "Không đủ tồn kho hoặc sản phẩm không tồn tại"),
    INTERNAL_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "Lỗi hệ thống");

    private final HttpStatus status;
    private final String message;
}
