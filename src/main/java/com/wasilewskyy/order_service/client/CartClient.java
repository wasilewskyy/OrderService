package com.wasilewskyy.order_service.client;

import com.wasilewskyy.order_service.config.FeignConfig;
import com.wasilewskyy.order_service.model.dto.CartDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@FeignClient(name = "cart-service", url = "${spring.cloud.openfeign.client.config.cartClient.url}", configuration = FeignConfig.class)
public interface CartClient {

    @GetMapping("/api/carts/{cartId}")
    CartDto getCart(@PathVariable("cartId") String cartId);

    @DeleteMapping("/api/carts/{cartId}/items")
    CartDto clearCart(@PathVariable("cartId") String cartId);
}
