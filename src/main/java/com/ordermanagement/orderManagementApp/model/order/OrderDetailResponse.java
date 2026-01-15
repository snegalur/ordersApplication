package com.ordermanagement.orderManagementApp.model.order;

import com.ordermanagement.orderManagementApp.model.user.UserDetailedResponse;

import java.time.LocalDate;
import java.util.List;

public record OrderDetailResponse(
        Long orderId,
        LocalDate orderDate,
        List<OrderItemResponse> items
) {}