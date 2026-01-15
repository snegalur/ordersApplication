package com.ordermanagement.orderManagementApp.model.user;

public record AddressResponse(
        Long addressId,
        String street,
        String city,
        String state,
        String stateCode,
        String zipCode,
        String country,
        boolean isDefault
) {}
