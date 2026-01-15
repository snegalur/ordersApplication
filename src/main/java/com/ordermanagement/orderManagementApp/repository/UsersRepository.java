package com.ordermanagement.orderManagementApp.repository;

import com.ordermanagement.orderManagementApp.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

public interface UsersRepository extends JpaRepository<User,Long> {

    @Query("SELECT u FROM User u WHERE u.username = :username or u.email =: username")
    Optional<User> findByUsernameOrEmail(String username);

    Optional<User> findByEmail(String email);

}
