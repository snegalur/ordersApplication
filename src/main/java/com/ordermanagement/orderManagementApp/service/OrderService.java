package com.ordermanagement.orderManagementApp.service;

import com.ordermanagement.orderManagementApp.model.order.OrderDetailResponse;
import com.ordermanagement.orderManagementApp.model.order.OrderRequest;

import java.util.List;

public interface OrderService {
    List<OrderDetailResponse> getAllOrders();

   OrderDetailResponse getOrderById(Long id);

    OrderDetailResponse createOrder(OrderRequest orderRequest);


}
