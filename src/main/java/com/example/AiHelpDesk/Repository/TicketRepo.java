package com.example.AiHelpDesk.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.AiHelpDesk.Entity.Ticket;

import java.util.Optional;

public interface TicketRepo extends JpaRepository<Ticket, Long> {
    Optional<Ticket> findById(Long id);
    Optional<Ticket> findByUserName(String userName);
}
