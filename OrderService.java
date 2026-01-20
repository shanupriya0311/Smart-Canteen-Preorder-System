package com.example.orderservice.service;

import java.util.List;
import com.example.orderservice.entity.Order;
import com.example.orderservice.entity.OrderStatus;
import com.example.orderservice.dto.OrderRequest;

public interface OrderService {

    Order placeOrder(OrderRequest request);

    Order getOrderById(Long id);

    Order updateOrderStatus(Long id, OrderStatus status);

    void cancelOrder(Long id);

    List<Order> getOrdersByUserId(Long userId);
}
