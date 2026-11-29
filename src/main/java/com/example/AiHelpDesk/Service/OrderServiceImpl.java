package com.example.AiHelpDesk.Service;

import com.example.AiHelpDesk.Entity.Order;
import com.example.AiHelpDesk.Repository.OrderRepo;
import org.springframework.stereotype.Service;

import java.util.Optional;


@Service
public class OrderServiceImpl implements OrderService {

    private OrderRepo orderRepo;
    public OrderServiceImpl(OrderRepo orderRepo) {
        this.orderRepo = orderRepo;
    }
    @Override
    public void createOrder(Order order) {
          orderRepo.save(order);
    }

    @Override
    public Optional<Order> findById(Long id) {
        return  orderRepo.findById(id);
    }

    @Override
    public Order findByEmail(String email) {
        return orderRepo.getOrderByEmail(email).orElse(null);
    }

    @Override
    public void cancel(Long id) {
        orderRepo.deleteById(id);
    }
}
