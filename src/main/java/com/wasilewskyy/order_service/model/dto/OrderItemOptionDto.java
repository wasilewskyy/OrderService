package com.wasilewskyy.order_service.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderItemOptionDto {
    private String type;
    private String value;
    private String displayName;
    private BigDecimal additionalPrice;
}
