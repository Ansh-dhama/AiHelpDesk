package com.example.AiHelpDesk.Service;

import com.example.AiHelpDesk.Entity.Order;

import java.util.Optional;

public interface OrderService {
     void createOrder(Order order);
     Optional<Order> findById(Long id);
 Order findByEmail(String email);
    void cancel(Long id);
}
