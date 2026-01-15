package com.ordermanagement.orderManagementApp.service.impl;


import com.ordermanagement.orderManagementApp.entity.User;
import com.ordermanagement.orderManagementApp.exception.UserAlreadyExistsException;
import com.ordermanagement.orderManagementApp.model.user.LoginRequest;
import com.ordermanagement.orderManagementApp.model.user.UserRequest;
import com.ordermanagement.orderManagementApp.repository.UsersRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class AuthenticationService {
    private final UsersRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    private static final Logger log = LoggerFactory.getLogger(AuthenticationService.class);

    private final AuthenticationManager authenticationManager;

    public AuthenticationService(
            UsersRepository userRepository,
            AuthenticationManager authenticationManager,
            PasswordEncoder passwordEncoder
    ) {
        this.authenticationManager = authenticationManager;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }



    public User signup(UserRequest input) {
        Optional<User> userOptional = userRepository.findByUsernameOrEmail(input.username());
        if (userOptional.isPresent()) {
            throw new UserAlreadyExistsException(input.email()+ " or "+ input.username()+" already exists");
        } else {
            User user = new User();
            user.setFirstName(input.firstName());
            user.setLastName(input.lastName());
            user.setEmail(input.email());
            user.setUsername(input.username());
            user.setRole("USER");
            user.setPassword(passwordEncoder.encode(input.password()));
            user.setCreateDateTime(LocalDateTime.now());
            user.setLastUpdatedDateTime(LocalDateTime.now());
            return userRepository.save(user);
        }
    }

    public User authenticate(LoginRequest input) {
        try {
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(input.username(), input.password()));
            return userRepository.findByUsernameOrEmail(input.username())
                    .orElseThrow();
        } catch (Exception e) {
            log.error("Exception Occurred: {} ", e.getMessage());
            throw e;
        }
    }
}