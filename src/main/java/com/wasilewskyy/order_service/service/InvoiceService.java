package com.wasilewskyy.order_service.service;

import com.wasilewskyy.order_service.model.entity.Order;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;

@Service
@Slf4j
public class InvoiceService {

    public String generateInvoice(Order order) {
        String invoiceNumber = generateInvoiceNumber(order);
        String invoiceUrl = String.format("https://invoices.example.com/%s.pdf", invoiceNumber);

        log.info("Generated invoice: {} for order: {}", invoiceNumber, order.getId());

        return invoiceUrl;
    }

    private String generateInvoiceNumber(Order order) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMM");
        String yearMonth = order.getCreatedAt().format(formatter);
        return String.format("FV/%s/%06d", yearMonth, order.getId());
    }
}
