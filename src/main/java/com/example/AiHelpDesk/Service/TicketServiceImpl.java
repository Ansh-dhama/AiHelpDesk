package com.example.AiHelpDesk.Service;

import com.example.AiHelpDesk.Entity.Ticket;
import com.example.AiHelpDesk.Repository.TicketRepo;
import org.springframework.stereotype.Service;

import java.util.Optional;


@Service
public class TicketServiceImpl implements TicketService {
    private TicketRepo ticketRepo;
    public TicketServiceImpl(TicketRepo ticketRepo){
        this.ticketRepo = ticketRepo;
    }
    @Override
    public void createTicket(Ticket ticket) {
        ticketRepo.save(ticket);
    }

    @Override
    public void updateTicket(Ticket ticket) {
        ticketRepo.save(ticket);
    }

    @Override
    public void deleteTicket(Ticket ticket) {
         ticketRepo.delete(ticket);
    }

    @Override
    public Optional<Ticket> getTicketById(Long Id) {
       return ticketRepo.findById(Id);
    }

    @Override
    public Optional<Ticket> getTicketByEmail(String email) {
        return ticketRepo.findByEmail(email);
    }
}
