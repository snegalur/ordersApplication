package com.ordermanagement.orderManagementApp.service.impl;

import com.ordermanagement.orderManagementApp.entity.*;
import com.ordermanagement.orderManagementApp.exception.NotFoundException;
import com.ordermanagement.orderManagementApp.model.order.OrderItemRequest;
import com.ordermanagement.orderManagementApp.model.order.OrderItemResponse;
import com.ordermanagement.orderManagementApp.model.order.OrderDetailResponse;
import com.ordermanagement.orderManagementApp.model.order.OrderRequest;
import com.ordermanagement.orderManagementApp.model.product.ProductResponse;
import com.ordermanagement.orderManagementApp.model.stock.StockResponse;
import com.ordermanagement.orderManagementApp.model.user.AddressResponse;
import com.ordermanagement.orderManagementApp.model.user.UserDetailedResponse;
import com.ordermanagement.orderManagementApp.repository.OrdersRepository;
import com.ordermanagement.orderManagementApp.repository.ProductRepository;
import com.ordermanagement.orderManagementApp.repository.UsersRepository;
import com.ordermanagement.orderManagementApp.service.OrderService;
import com.ordermanagement.orderManagementApp.util.AuthHelper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class OrderServiceImpl implements OrderService {

    private static final Logger log = LoggerFactory.getLogger(OrderServiceImpl.class);

    @Autowired
    AuthHelper authHelper;

    @Autowired
    OrdersRepository ordersRepository;

    @Autowired
    ProductRepository productRepository;

    @Autowired
    UsersRepository usersRepository;

    @Override
    public List<OrderDetailResponse> getAllOrders() {
        log.info("Getting all Orders ");
        return ordersRepository.findAll()
                .stream()
                .map(order -> new OrderDetailResponse(
                        order.getId(),
                        order.getOrderDate(),
                        //mapUser(order.getUser()),
                        order.getItems()
                                .stream()
                                .map(this::mapOrderItem)
                                .toList()
                ))
                .toList();

    }

    @Override
    public OrderDetailResponse getOrderById(Long id) {
        Orders order = ordersRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Order not found with orderId: " + id));

        return new OrderDetailResponse(
                order.getId(),
                order.getOrderDate(),
              //  mapUser(order.getUser()),
                order.getItems()
                        .stream()
                        .map(this::mapOrderItem)
                        .toList()
        );
    }

    private UserDetailedResponse mapUser(User user) {
        if (user == null) return null;

        // Map all addresses
        List<AddressResponse> addressResponses = user.getAddresses().stream()
                .map(addr -> new AddressResponse(
                        addr.getId(),
                        addr.getStreet(),
                        addr.getCity(),
                        addr.getState(),
                        addr.getState_code(),
                        addr.getZipCode(),
                        addr.getCountry(),
                        addr.isDefault()
                ))
                .toList();

        // Return UserResponse with all addresses
        return new UserDetailedResponse(
                user.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getUsername(),
                user.getEmail(),
                user.getRole(),
                addressResponses
        );
    }


    private OrderItemResponse mapOrderItem(OrderItem item) {
        return new OrderItemResponse(
                item.getId(),
                item.getQuantity(),
                mapProduct(item.getProduct())
        );
    }

    private ProductResponse mapProduct(Products p) {
        return new ProductResponse(
                p.getProductId(),
                p.getProductName(),
                p.getUnitPrice()
               // mapStock(p.getStock())
        );
    }



    @Override
    public OrderDetailResponse createOrder(OrderRequest orderRequest) {
        Long userId = authHelper.getCurrentUserId();
        Optional<User> userOptional = usersRepository.findById(userId);
        log.info(" UserId: {} trying to place the order ", userId);
        Orders orders = new Orders();
        orders.setOrderDate(LocalDate.now());
        orders.setUser(userOptional.get());
        List<OrderItem> orderItems = new ArrayList<>();
        for(OrderItemRequest orderItemRequest : orderRequest.items()){
            OrderItem orderItem = new OrderItem();
            orderItem.setQuantity(orderItemRequest.quantity());
            Optional<Products> productsOptional =  productRepository.findById(orderItemRequest.productId());
            productsOptional.ifPresent(orderItem::setProduct);
            orderItems.add(orderItem);
        }
        orders.setItems(orderItems);
        ordersRepository.save(orders);

        return new OrderDetailResponse(orders.getId(),
                orders.getOrderDate(),mapOrderItemToOrderItemResponse(orders.getItems()));
    }

    private List<OrderItemResponse> mapOrderItemToOrderItemResponse(List<OrderItem> items) {
        List<OrderItemResponse> orderItemResponses = new ArrayList<>();
        for(OrderItem orderItem : items){
            OrderItemResponse orderItemResponse = new OrderItemResponse(orderItem.getId(),
                    orderItem.getQuantity(), mapProduct(orderItem.getProduct()));
            orderItemResponses.add(orderItemResponse);
        }
        return orderItemResponses;
    }
}
