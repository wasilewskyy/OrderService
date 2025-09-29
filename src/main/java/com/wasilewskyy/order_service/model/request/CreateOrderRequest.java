package com.wasilewskyy.order_service.model.request;

import com.wasilewskyy.order_service.model.enums.DeliveryMethod;
import com.wasilewskyy.order_service.model.enums.PaymentMethod;
import lombok.Data;

@Data
public class CreateOrderRequest {
    private String cartId;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String street;
    private String city;
    private String postalCode;
    private String country;
    private PaymentMethod paymentMethod;
    private DeliveryMethod deliveryMethod;
}
