package com.wasilewskyy.order_service.model.dto;

import com.wasilewskyy.order_service.model.enums.DeliveryMethod;
import com.wasilewskyy.order_service.model.enums.OrderStatus;
import com.wasilewskyy.order_service.model.enums.PaymentMethod;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderDto {
    private Long id;
    private String cartId;
    private OrderStatus status;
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
    private BigDecimal totalAmount;
    private BigDecimal deliveryCost;
    private String currency;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private List<OrderItemDto> items;
    private String invoiceUrl;
}
