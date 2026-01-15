package com.ordermanagement.orderManagementApp.controller.user;

import com.ordermanagement.orderManagementApp.model.user.UserDetailedResponse;
import com.ordermanagement.orderManagementApp.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/v1/api/users")
@Tag(name = "User Management", description = "Operations related Users")
public class UserController {

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    private final UserService userService;

    @GetMapping("/")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Users Found", content = { @Content(mediaType = "application/json",
                    schema = @Schema(implementation = UserDetailedResponse.class)) }),
            @ApiResponse(responseCode = "400", description = "Invalid request",
                    content = @Content),
            @ApiResponse(responseCode = "404", description = "Users not found",
                    content = @Content) })
    @Operation(summary = "Get All Users")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<UserDetailedResponse>> getAllUsers(){
        List<UserDetailedResponse> userDetailedResponses = userService.getAllUsers();
        return ResponseEntity.status(HttpStatus.OK).body(userDetailedResponses);
    }

    @GetMapping("/{id}")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Users Found", content = { @Content(mediaType = "application/json",
                    schema = @Schema(implementation = UserDetailedResponse.class)) }),
            @ApiResponse(responseCode = "400", description = "Invalid request",
                    content = @Content),
            @ApiResponse(responseCode = "404", description = "Users not found",
                    content = @Content) })
    @Operation(summary = "Get All Users")

    public ResponseEntity<UserDetailedResponse> getAUserById(@PathVariable long id){
        UserDetailedResponse userDetailedResponse = userService.getUserById(id);
        return ResponseEntity.status(HttpStatus.OK).body(userDetailedResponse);
    }
}
