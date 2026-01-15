package com.ordermanagement.orderManagementApp.model.order;

import io.swagger.v3.oas.annotations.media.Schema;

public record OrderItemRequest(
        @Schema(description = "Unique ID of the Ordered item", example = "123")
        Long id,
        @Schema(description = " ID of the product", example = "123")
        Long productId,
        @Schema(description = "Name of the product", example = "Laptop")
        String name,
        @Schema(description = "Price in local currency", example = "999.99")
        double price,
        @Schema(description = "Price in local currency", example = "1")
        Long quantity
) {}
