package com.wasilewskyy.order_service.model.enums;

public enum DeliveryMethod {
    COURIER(15.00),
    POST(10.00),
    INPOST_LOCKER(12.00),
    PICKUP_POINT(0.00);

    private final double cost;

    DeliveryMethod(double cost) {
        this.cost = cost;
    }

    public double getCost() {
        return cost;
    }
}
