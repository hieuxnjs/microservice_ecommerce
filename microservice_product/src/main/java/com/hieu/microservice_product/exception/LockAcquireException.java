package com.hieu.microservice_product.exception;

public class LockAcquireException extends RuntimeException {

    public LockAcquireException(String message) {
        super(message);
    }
}
