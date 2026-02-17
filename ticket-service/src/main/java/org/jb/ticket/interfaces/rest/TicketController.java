package org.jb.ticket.interfaces.rest;

import jakarta.validation.Valid;
import org.jb.ticket.application.service.TicketService;
import org.jb.ticket.domain.model.Ticket;
import org.jb.ticket.infrastructure.mapper.TicketMapper;
import org.jb.ticket.interfaces.rest.dto.TicketDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    private final TicketService ticketService;
    private final TicketMapper ticketMapper;

    public TicketController(TicketService ticketService, TicketMapper ticketMapper) {
        this.ticketService = ticketService;
        this.ticketMapper = ticketMapper;
    }

    @PostMapping
    public ResponseEntity<TicketDto> createTicket(@Valid @RequestBody TicketDto ticketDto) {
        Ticket ticket = ticketMapper.toEntity(ticketDto);
        Ticket created = ticketService.createTicket(ticket);
        return ResponseEntity.status(HttpStatus.CREATED).body(ticketMapper.toDto(created));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TicketDto> updateTicket(@PathVariable Long id, @Valid @RequestBody TicketDto ticketDto) {
        Ticket ticket = ticketMapper.toEntity(ticketDto);
        Ticket updated = ticketService.updateTicket(id, ticket);
        return ResponseEntity.ok(ticketMapper.toDto(updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTicket(@PathVariable Long id) {
        ticketService.deleteTicket(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<TicketDto>> getAllTickets() {
        List<Ticket> tickets = ticketService.getAllTickets();
        return ResponseEntity.ok(ticketMapper.toDtoList(tickets));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TicketDto> getTicketById(@PathVariable Long id) {
        Ticket ticket = ticketService.getTicketById(id);
        return ResponseEntity.ok(ticketMapper.toDto(ticket));
    }

    @GetMapping("/search")
    public ResponseEntity<List<TicketDto>> searchByPerformer(@RequestParam String performer) {
        List<Ticket> tickets = ticketService.searchByPerformer(performer);
        return ResponseEntity.ok(ticketMapper.toDtoList(tickets));
    }

}
