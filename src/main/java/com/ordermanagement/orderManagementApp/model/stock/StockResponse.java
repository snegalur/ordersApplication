package com.ordermanagement.orderManagementApp.model.stock;

public record StockResponse(
        Long stockId,
        Integer availableQuantity,
        Long productId
) {}

