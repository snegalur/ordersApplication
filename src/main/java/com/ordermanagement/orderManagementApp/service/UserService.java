package com.ordermanagement.orderManagementApp.service;

import com.ordermanagement.orderManagementApp.model.user.UserDetailedResponse;
import com.ordermanagement.orderManagementApp.model.user.UserRequest;
import jakarta.validation.Valid;

import java.util.List;

public interface UserService {
    List<UserDetailedResponse> getAllUsers();

    UserDetailedResponse getUserById(long id);
}
