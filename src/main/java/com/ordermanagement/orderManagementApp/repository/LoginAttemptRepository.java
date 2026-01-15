package com.ordermanagement.orderManagementApp.repository;

import com.ordermanagement.orderManagementApp.entity.LoginAttempts;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface LoginAttemptRepository extends JpaRepository<LoginAttempts, Long> {

    @Query("SELECT l FROM LoginAttempts l WHERE l.userName = :email ORDER BY l.lastSuccessfulLoginDate DESC")
    List<LoginAttempts> findRecent(String email);
}
