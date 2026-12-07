package com.hieu.microservice_order.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum ErrorCode {
    VALIDATION_ERROR(HttpStatus.BAD_REQUEST, "Dữ liệu không hợp lệ"),
    CATEGORY_INVALID_PARENT(HttpStatus.BAD_REQUEST, "Danh mục cha không hợp lệ"),
    CATEGORY_NOT_FOUND(HttpStatus.NOT_FOUND, "Không tìm thấy danh mục"),
    PRODUCT_NOT_FOUND(HttpStatus.NOT_FOUND, "Không tìm thấy sản phẩm"),
    CATEGORY_EXISTS(HttpStatus.CONFLICT, "Tên danh mục đã tồn tại"),
    CATEGORY_IN_USE(HttpStatus.CONFLICT, "Danh mục đang có sản phẩm hoặc danh mục con"),
    INVALID_REQUEST(HttpStatus.BAD_REQUEST, "Request không hợp lệ"),
    UNAUTHORIZED(HttpStatus.UNAUTHORIZED, "Thiếu thông tin người dùng"),
    ORDER_NOT_FOUND(HttpStatus.NOT_FOUND, "Không tìm thấy đơn hàng"),
    INVALID_ORDER_STATE(HttpStatus.CONFLICT, "Không thể chuyển trạng thái đơn hàng"),
    DUPLICATE_PRODUCT_IN_ORDER(HttpStatus.BAD_REQUEST, "Sản phẩm bị trùng trong đơn"),
    ORDER_CONCURRENT_UPDATE(HttpStatus.CONFLICT, "Đơn hàng vừa được cập nhật, vui lòng thử lại"),
    INSUFFICIENT_STOCK(HttpStatus.CONFLICT, "Không đủ tồn kho"),
    PRODUCT_SERVICE_UNAVAILABLE(HttpStatus.SERVICE_UNAVAILABLE, "Không kết nối được ProductService"),
    PRODUCT_SERVICE_ERROR(HttpStatus.BAD_GATEWAY, "ProductService trả về lỗi"),
    INTERNAL_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "Lỗi hệ thống");

    private final HttpStatus status;
    private final String message;
}
