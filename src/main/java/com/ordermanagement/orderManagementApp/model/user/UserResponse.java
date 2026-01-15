package com.ordermanagement.orderManagementApp.model.user;

import java.util.List;

public record UserResponse(
        Long userId,
        String userName,
        String firstName,
        String lastName
) {
}
