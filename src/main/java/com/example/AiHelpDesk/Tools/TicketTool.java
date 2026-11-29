package com.example.AiHelpDesk.Tools;

import com.example.AiHelpDesk.Entity.Order;
import com.example.AiHelpDesk.Entity.Ticket;
import com.example.AiHelpDesk.Service.TicketService;
import com.example.AiHelpDesk.Service.TicketServiceImpl;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.Optional;


@Component
public class TicketTool {

    private TicketService ticketService;

    public TicketTool(TicketServiceImpl ticketService) {
        this.ticketService = ticketService;
    }

    @Tool(description = "This is used to create the ticket")
    public void createTicket(Ticket ticket){
        ticket.setId(null);

        ticketService.createTicket(ticket);
    }

    @Tool(description = "This is used to update ticket if ticket already exists")
    public void updateTicket(Ticket ticket){
        ticketService.updateTicket(ticket);
    }


    @Tool(description = "This is used to find ticket by id")
    public Optional<Ticket> findById(Long Id){
       return ticketService.getTicketById(Id);
    }

    @Tool(description = "This is used to find ticket By email")
    public Optional<Ticket> findByEmail(String email){
       return ticketService.getTicketByEmail(email);
    }


}
