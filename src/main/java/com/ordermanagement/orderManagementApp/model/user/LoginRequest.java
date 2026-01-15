package com.ordermanagement.orderManagementApp.model.user;

import io.swagger.v3.oas.annotations.media.Schema;

public record LoginRequest(
        @Schema(description = "username", example = "JDoe")
        String username,
        @Schema(description = "password", example = "123456")
        String password
) {
}
