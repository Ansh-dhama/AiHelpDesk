package com.example.AiHelpDesk.Service;

import com.example.AiHelpDesk.Entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TicketService {

    Optional<Ticket> createTicket(Ticket ticket);

    Optional<Ticket> updateTicket(Ticket ticket);

    void deleteTicket(Ticket ticket);

    Optional<Ticket> getTicketById(Long id);

    Optional<Ticket> getTicketByEmail(String email);
}
