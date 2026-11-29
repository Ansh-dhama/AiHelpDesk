package com.example.AiHelpDesk.Tools;

import com.example.AiHelpDesk.Entity.Order;
import com.example.AiHelpDesk.Service.OrderService;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.util.Optional;


@Component
public class OrderTool {
    private OrderService orderService;

    OrderTool(OrderService orderService){
        this.orderService = orderService;
    }


    @Tool(description = "To check order is persent")
    public Optional<Order> checkOrder(Long id){
        return orderService.findById(id);
    }

    @Tool(description = "To create the order")
    public void createOrder(@ToolParam(description = "      private List<String> items = new ArrayList<>();\n;\n" +
            "    private  String email;\n" +
            "    private double price; set the price acc to you as a generic price") Order order){
         orderService.createOrder(order);
    }
    @Tool(description = "To cancel order")
    public void cancelOrder(Long id){
        orderService.cancel(id);
    }
    @Tool(description = "To get with email")
    public Order findOrderByEmail(String email){
        return orderService.findByEmail(email);
    }
}
