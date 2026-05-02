package io.portfolio.ticketservice.model.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Version;
import org.springframework.data.relational.core.mapping.Table;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("events")
public class Event {
    @Id
    private Long id;
    private String title;
    private String description;
    private LocalDateTime startTime;
    private Integer totalCapacity;
    private Integer availableTickets;

    @Version
    private Long version; // Optimistic Locking
}