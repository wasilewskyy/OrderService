package com.wasilewskyy.order_service.model.dto;

import com.wasilewskyy.order_service.model.enums.DeliveryMethod;
import com.wasilewskyy.order_service.model.enums.PaymentMethod;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderSummaryDto {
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
    private BigDecimal subtotal;
    private BigDecimal deliveryCost;
    private BigDecimal totalAmount;
    private String currency;
    private List<OrderItemDto> items;
}
