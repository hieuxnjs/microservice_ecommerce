package com.hieu.microservice_order.enums;

public enum OrderStatus {
    PENDING, CONFIRMED, PROCESSING, SHIPPING, DELIVERED, CANCELLED;

    public boolean canTransitionTo(OrderStatus next) {
        return switch (this) {
            case PENDING    -> next == CONFIRMED || next == CANCELLED;
            case CONFIRMED  -> next == PROCESSING || next == CANCELLED;
            case PROCESSING -> next == SHIPPING || next == CANCELLED;
            case SHIPPING   -> next == DELIVERED;
            case DELIVERED, CANCELLED -> false;
        };
    }
}
