package com.wasilewskyy.order_service.service;

import com.wasilewskyy.order_service.client.CartClient;
import com.wasilewskyy.order_service.exception.OrderNotFoundException;
import com.wasilewskyy.order_service.mapper.OrderMapper;
import com.wasilewskyy.order_service.model.dto.CartDto;
import com.wasilewskyy.order_service.model.dto.CartItemDto;
import com.wasilewskyy.order_service.model.dto.OrderDto;
import com.wasilewskyy.order_service.model.entity.Order;
import com.wasilewskyy.order_service.model.entity.OrderItem;
import com.wasilewskyy.order_service.model.entity.OrderItemOption;
import com.wasilewskyy.order_service.model.enums.OrderStatus;
import com.wasilewskyy.order_service.model.request.CreateOrderRequest;
import com.wasilewskyy.order_service.repository.OrderRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final CartClient cartClient;
    private final OrderMapper orderMapper;
    private final InvoiceService invoiceService;

    @Override
    public OrderDto createOrder(CreateOrderRequest request) {
        CartDto cart = cartClient.getCart(request.getCartId());

        if (cart.getItems() == null || cart.getItems().isEmpty()) {
            throw new IllegalStateException("Cannot create order from empty cart");
        }

        Order order = new Order();
        order.setCartId(request.getCartId());
        order.setStatus(OrderStatus.PENDING);

        order.setFirstName(request.getFirstName());
        order.setLastName(request.getLastName());
        order.setEmail(request.getEmail());
        order.setPhone(request.getPhone());

        order.setStreet(request.getStreet());
        order.setCity(request.getCity());
        order.setPostalCode(request.getPostalCode());
        order.setCountry(request.getCountry());

        order.setPaymentMethod(request.getPaymentMethod());
        order.setDeliveryMethod(request.getDeliveryMethod());

        BigDecimal deliveryCost = BigDecimal.valueOf(request.getDeliveryMethod().getCost());
        order.setDeliveryCost(deliveryCost);
        order.setTotalAmount(cart.getTotal().add(deliveryCost));
        order.setCurrency(cart.getCurrency());

        for (CartItemDto cartItem : cart.getItems()) {
            OrderItem orderItem = new OrderItem();
            orderItem.setProductId(cartItem.getProductId());
            orderItem.setProductName(cartItem.getProductName());
            orderItem.setProductType(cartItem.getProductType());
            orderItem.setBasePrice(cartItem.getBasePrice());
            orderItem.setItemPrice(cartItem.getItemPrice());
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setLineTotal(cartItem.getLineTotal());

            if (cartItem.getSelectedOptions() != null) {
                List<OrderItemOption> options = cartItem.getSelectedOptions().stream()
                        .map(opt -> new OrderItemOption(
                                opt.getType(),
                                opt.getValue(),
                                opt.getDisplayName(),
                                opt.getAdditionalPrice()
                        ))
                        .toList();
                orderItem.setSelectedOptions(options);
            }

            order.addItem(orderItem);
        }

        Order savedOrder = orderRepository.save(order);

        try {
            cartClient.clearCart(request.getCartId());
        } catch (Exception e) {
            log.warn("Failed to clear cart after order creation: {}", e.getMessage());
        }

        log.info("Created order with id: {} for customer: {} {}",
                savedOrder.getId(), request.getFirstName(), request.getLastName());

        return orderMapper.toDto(savedOrder);
    }

    @Override
    public OrderDto getOrderById(Long orderId) {
        Order order = findOrderById(orderId);
        return orderMapper.toDto(order);
    }

    @Override
    public List<OrderDto> getAllOrders() {
        return orderRepository.findAll().stream()
                .map(orderMapper::toDto)
                .toList();
    }

    @Override
    public List<OrderDto> getOrdersByEmail(String email) {
        return orderRepository.findByEmail(email).stream()
                .map(orderMapper::toDto)
                .toList();
    }

    @Override
    public OrderDto cancelOrder(Long orderId) {
        Order order = findOrderById(orderId);

        if (order.getStatus() == OrderStatus.SHIPPED ||
                order.getStatus() == OrderStatus.DELIVERED) {
            throw new IllegalStateException("Cannot cancel order in status: " + order.getStatus());
        }

        order.setStatus(OrderStatus.CANCELLED);
        Order updated = orderRepository.save(order);

        log.info("Cancelled order with id: {}", orderId);
        return orderMapper.toDto(updated);
    }

    @Override
    public OrderDto generateInvoice(Long orderId) {
        Order order = findOrderById(orderId);

        String invoiceUrl = invoiceService.generateInvoice(order);
        order.setInvoiceUrl(invoiceUrl);
        order.setStatus(OrderStatus.CONFIRMED);

        Order updated = orderRepository.save(order);

        log.info("Generated invoice for order: {}", orderId);
        return orderMapper.toDto(updated);
    }

    private Order findOrderById(Long orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException("Order not found with id: " + orderId));
    }
}
