package com.ordermanagement.orderManagementApp.model.product;

import com.ordermanagement.orderManagementApp.model.stock.StockResponse;

import java.math.BigDecimal;

public record ProductResponse(
        Long productId,
        String name,
        BigDecimal price
) {}

