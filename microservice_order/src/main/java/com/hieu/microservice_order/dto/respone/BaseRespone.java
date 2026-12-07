package com.hieu.microservice_order.dto.respone;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class BaseRespone<T> {
    private String code;
    private String message;
    private T data;

    public BaseRespone(String code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

    public BaseRespone(T data, String message) {
        this("SUCCESS", message, data);
    }

    public static <T> BaseRespone<T> success(T data) {
        return new BaseRespone<>("SUCCESS", "Success", data);
    }

    public static <T> BaseRespone<T> error(String code, String message, T data) {
        return new BaseRespone<>(code, message, data);
    }
}
