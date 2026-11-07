package com.example.AiHelpDesk.Entity;


import com.example.AiHelpDesk.Enums.Priority;
import com.example.AiHelpDesk.Enums.Status;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Setter
@Getter
@Table(name = "Ticket")
public class Ticket {

    @Id
    @GeneratedValue
    private Long id;

    private String summary;

    @Column(unique = true)
    private String userName;
    @Enumerated(EnumType.STRING)
    private Status status;

    @Enumerated(EnumType.STRING)
    private Priority priority;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;


}
