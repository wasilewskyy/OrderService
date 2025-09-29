package com.wasilewskyy.order_service.service;

import com.wasilewskyy.order_service.model.dto.OrderDto;
import com.wasilewskyy.order_service.model.request.CreateOrderRequest;

import java.util.List;

public interface OrderService {
    OrderDto createOrder(CreateOrderRequest request);
    OrderDto getOrderById(Long orderId);
    List<OrderDto> getAllOrders();
    List<OrderDto> getOrdersByEmail(String email);
    OrderDto cancelOrder(Long orderId);
    OrderDto generateInvoice(Long orderId);
}
