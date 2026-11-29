package com.example.AiHelpDesk.Repository;

import com.example.AiHelpDesk.Entity.Order;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface OrderRepo extends CrudRepository<Order,Long> {
    Optional<Order> getOrderById(Long id);
    Optional<Order> getOrderByEmail(String email);
}
