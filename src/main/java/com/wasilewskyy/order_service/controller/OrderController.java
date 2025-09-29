package com.wasilewskyy.order_service.controller;

import com.wasilewskyy.order_service.model.dto.OrderDto;
import com.wasilewskyy.order_service.model.request.CreateOrderRequest;
import com.wasilewskyy.order_service.service.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @Operation(summary = "Create new order from cart")
    @PostMapping
    public OrderDto createOrder(@RequestBody CreateOrderRequest request) {
        return orderService.createOrder(request);
    }

    @Operation(summary = "Get order by ID")
    @GetMapping("/{orderId}")
    public OrderDto getOrder(@PathVariable Long orderId) {
        return orderService.getOrderById(orderId);
    }

    @Operation(summary = "Get all orders")
    @GetMapping
    public List<OrderDto> getAllOrders() {
        return orderService.getAllOrders();
    }

    @Operation(summary = "Get orders by email")
    @GetMapping("/by-email")
    public List<OrderDto> getOrdersByEmail(@RequestParam String email) {
        return orderService.getOrdersByEmail(email);
    }

    @Operation(summary = "Cancel order")
    @PostMapping("/{orderId}/cancel")
    public OrderDto cancelOrder(@PathVariable Long orderId) {
        return orderService.cancelOrder(orderId);
    }

    @Operation(summary = "Generate invoice for order")
    @PostMapping("/{orderId}/invoice")
    public OrderDto generateInvoice(@PathVariable Long orderId) {
        return orderService.generateInvoice(orderId);
    }
}
