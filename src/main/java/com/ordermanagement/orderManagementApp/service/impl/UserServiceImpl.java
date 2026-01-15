package com.ordermanagement.orderManagementApp.service.impl;

import com.ordermanagement.orderManagementApp.entity.User;
import com.ordermanagement.orderManagementApp.exception.DuplicateException;
import com.ordermanagement.orderManagementApp.exception.NotFoundException;
import com.ordermanagement.orderManagementApp.model.user.AddressResponse;
import com.ordermanagement.orderManagementApp.model.user.UserDetailedResponse;
import com.ordermanagement.orderManagementApp.model.user.UserRequest;
import com.ordermanagement.orderManagementApp.repository.UsersRepository;
import com.ordermanagement.orderManagementApp.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {


    private static final Logger log = LoggerFactory.getLogger(UserServiceImpl.class);


    @Autowired
    UsersRepository usersRepository;

    @Override
    public List<UserDetailedResponse> getAllUsers() {
        List<UserDetailedResponse> userDetailedResponses = new ArrayList<>();
        List<User> allUsers = usersRepository.findAll();
        for (User user : allUsers) {
            List<AddressResponse> addresses = getAddressOfUser(user);
            UserDetailedResponse userDetailedResponse = new UserDetailedResponse(
                    user.getId(),
                    user.getUsername(),
                    user.getFirstName(),
                    user.getLastName(),
                    user.getEmail(),
                    user.getRole(),
                    addresses
            );
          log.info("UserName: {}", user.getUsername());
            userDetailedResponses.add(userDetailedResponse);
        }
        return userDetailedResponses;
    }


    @Override
    public UserDetailedResponse getUserById(long id) {
        Optional<User> userOptional = usersRepository.findById(id);
        if(userOptional.isPresent()){
            User user = userOptional.get();
            List<AddressResponse> addressResponses = getAddressOfUser(user);
            UserDetailedResponse userDetailedResponse = new UserDetailedResponse(
                    user.getId(),
                    user.getUsername(),
                    user.getFirstName(),
                    user.getLastName(),
                    user.getEmail(),
                    user.getRole(),
                    addressResponses
            );
            return userDetailedResponse;
        }
        throw new NotFoundException(" UserID:  "+id+" Not Found");
    }

    private List<AddressResponse> getAddressOfUser(User user) {
        List<AddressResponse> addresses = user.getAddresses().stream()
                .map(address -> new AddressResponse(
                        address.getId(),
                        address.getStreet(),
                        address.getCity(),
                        address.getState(),
                        address.getState_code(),
                        address.getZipCode(),
                        address.getCountry(),
                        address.isDefault()
                ))
                .toList();
        return addresses;
    }
}

