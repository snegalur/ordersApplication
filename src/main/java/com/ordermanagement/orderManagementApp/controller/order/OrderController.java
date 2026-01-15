package com.ordermanagement.orderManagementApp.controller.order;

import com.ordermanagement.orderManagementApp.model.order.OrderDetailResponse;
import com.ordermanagement.orderManagementApp.model.order.OrderRequest;
import com.ordermanagement.orderManagementApp.service.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@RestController
@RequestMapping("/v1/api/orders")
@Tag(name = "Order Management", description = "Operations related Orders")
public class OrderController {

    private static final Logger log = LoggerFactory.getLogger(OrderController.class);

    @Autowired
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    OrderService orderService;

    @GetMapping("/")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Results are ok", content = { @Content(mediaType = "application/json",
                    schema = @Schema(implementation = OrderDetailResponse.class)) }),
            @ApiResponse(responseCode = "400", description = "Invalid request",
                    content = @Content),
            @ApiResponse(responseCode = "404", description = "resource not found",
                    content = @Content) })
    @Operation(summary = "Get All Orders")
    public ResponseEntity<List<OrderDetailResponse>> getAllOrders(){
        log.info("Entered getAllOrders Method");
        List<OrderDetailResponse> orderDetailResponse = orderService.getAllOrders();
        return ResponseEntity.status(HttpStatus.OK).body(orderDetailResponse);
    }

  @GetMapping("/{id}")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "OrderID Found are ok", content = { @Content(mediaType = "application/json",
                    schema = @Schema(implementation = OrderDetailResponse.class)) }),
            @ApiResponse(responseCode = "400", description = "Invalid request",
                    content = @Content),
            @ApiResponse(responseCode = "404", description = "OrderId not found",
                    content = @Content) })
    @Operation(summary = "Get Order by ID")
    public ResponseEntity<OrderDetailResponse> getOrderById(@PathVariable Long id){
        OrderDetailResponse orderDetailResponse = orderService.getOrderById(id);
        return ResponseEntity.status(HttpStatus.OK).body(orderDetailResponse);
    }

@PostMapping("/")
@ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Order Created", content = { @Content(mediaType = "application/json",
                schema = @Schema(implementation = OrderDetailResponse.class)) }),
        @ApiResponse(responseCode = "400", description = "Invalid request",
                content = @Content),
        @ApiResponse(responseCode = "403", description = "Unauthorized user",
                content = @Content),
        @ApiResponse(responseCode = "503", description = "Service Unavailable",
                content = @Content) })
@Operation(summary = "Get Order by ID")
public ResponseEntity<OrderDetailResponse> createOrder(@RequestBody OrderRequest orderRequest){
    OrderDetailResponse orderDetailResponse = orderService.createOrder(orderRequest);
    return ResponseEntity.status(HttpStatus.CREATED).body(orderDetailResponse);
}


}
