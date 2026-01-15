package com.ordermanagement.orderManagementApp.repository;

import com.ordermanagement.orderManagementApp.entity.Orders;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

public interface OrdersRepository extends JpaRepository<Orders, Long> {
}
