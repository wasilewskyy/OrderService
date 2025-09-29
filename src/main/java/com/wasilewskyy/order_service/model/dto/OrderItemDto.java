package com.wasilewskyy.order_service.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderItemDto {
    private Long id;
    private Long productId;
    private String productName;
    private String productType;
    private BigDecimal basePrice;
    private BigDecimal itemPrice;
    private Integer quantity;
    private BigDecimal lineTotal;
    private List<OrderItemOptionDto> selectedOptions;
}
