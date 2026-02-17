package org.jb.ticket.domain.repository;

import org.jb.ticket.domain.model.Ticket;

import java.util.List;
import java.util.Optional;

public interface TicketRepository {

    Ticket save(Ticket ticket);

    Optional<Ticket> findById(Long id);

    List<Ticket> findAll();

    List<Ticket> findByPerformerName(String performerName);

    void deleteById(Long id);

    boolean existsById(Long id);

}
