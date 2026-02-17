package org.jb.ticket.interfaces.rest.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TicketDto(
        Long id,
        @NotBlank(message = "Event name is required")
        String eventName,
        @NotBlank(message = "Performer name is required")
        String performerName,
        @NotBlank(message = "Venue is required")
        String venue,
        @NotNull(message = "Event date is required")
        LocalDateTime eventDate,
        @NotNull(message = "Price is required")
        @Positive(message = "Price must be positive")
        BigDecimal price,
        Integer seatNumber,
        Long personId
) {
}
