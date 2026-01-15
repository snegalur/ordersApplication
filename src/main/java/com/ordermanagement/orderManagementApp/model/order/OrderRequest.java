package com.ordermanagement.orderManagementApp.model.order;


import java.util.List;

public record OrderRequest(
        List<OrderItemRequest> items) {}
