package com.ordermanagement.orderManagementApp.model.stock;

public record StockRequest(
        Integer availableQuantity,
        Long productId
) {}
