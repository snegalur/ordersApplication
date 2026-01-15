package com.ordermanagement.orderManagementApp.model.user;

import java.util.List;

public record UserDetailedResponse(
        Long userId,
        String userName,
        String firstName,
        String lastName,
        String email,
        String role,
        List<AddressResponse> addresses
) {}

