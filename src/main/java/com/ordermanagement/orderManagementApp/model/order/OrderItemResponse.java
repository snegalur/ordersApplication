package com.ordermanagement.orderManagementApp.model.order;

import com.ordermanagement.orderManagementApp.model.product.ProductResponse;

public record OrderItemResponse(
        Long orderItemId,
        Long quantity,
        ProductResponse product
) {}

