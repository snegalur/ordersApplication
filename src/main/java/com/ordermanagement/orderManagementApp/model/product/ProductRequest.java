package com.ordermanagement.orderManagementApp.model.product;

public record ProductRequest(
        String name,
        Double price,
        Integer initialStock // optional: used to create stock on product creation
) {}

