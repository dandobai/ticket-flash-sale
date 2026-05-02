package io.portfolio.ticketservice.model.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("tickets")
public class Ticket {
    @Id
    private Long id;
    private Long eventId;
    private Long userId;
    private String status; // PENDING, CONFIRMED, CANCELLED
    private LocalDateTime createdAt;
}