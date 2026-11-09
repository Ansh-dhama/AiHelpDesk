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
    public Optional<Ticket> createTicket(Ticket ticket) {
        return ticketRepo.save(ticket) != null ? Optional.of(ticket) : Optional.empty();
    }

    @Override
    public Optional<Ticket> updateTicket(Ticket ticket) {
        return ticketRepo.save(ticket) != null ? Optional.of(ticket) : Optional.empty();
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
