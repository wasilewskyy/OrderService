package com.wasilewskyy.order_service.mapper;

import com.wasilewskyy.order_service.model.dto.OrderDto;
import com.wasilewskyy.order_service.model.dto.OrderItemDto;
import com.wasilewskyy.order_service.model.dto.OrderItemOptionDto;
import com.wasilewskyy.order_service.model.entity.Order;
import com.wasilewskyy.order_service.model.entity.OrderItem;

import com.wasilewskyy.order_service.model.entity.OrderItemOption;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    OrderDto toDto(Order order);

    OrderItemDto toItemDto(OrderItem item);

    OrderItemOptionDto toOptionDto(OrderItemOption option);
}