package com.ordermanagement.orderManagementApp.model.user;

import io.swagger.v3.oas.annotations.media.Schema;

public record UserRequest(
        @Schema(description = "username", example = "JDoe")
        String username,
        @Schema(description = "firstName", example = "John")
        String firstName,
        @Schema(description = "lastName", example = "Doe")
        String lastName,
        @Schema(description = "email", example = "John@Doe.com")
        String email,
        @Schema(description = "password", example = "123456")
        String password
) {}

