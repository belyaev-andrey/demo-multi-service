package org.jb.ticket.infrastructure.persistence;

import org.jb.ticket.domain.model.Ticket;
import org.jb.ticket.domain.repository.TicketRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
class JdbcTicketRepository implements TicketRepository {

    private final SpringDataTicketRepository springDataRepository;

    JdbcTicketRepository(SpringDataTicketRepository springDataRepository) {
        this.springDataRepository = springDataRepository;
    }

    @Override
    public Ticket save(Ticket ticket) {
        return springDataRepository.save(ticket);
    }

    @Override
    public Optional<Ticket> findById(Long id) {
        return springDataRepository.findById(id);
    }

    @Override
    public List<Ticket> findAll() {
        List<Ticket> tickets = new ArrayList<>();
        springDataRepository.findAll().forEach(tickets::add);
        return tickets;
    }

    @Override
    public List<Ticket> findByPerformerName(String performerName) {
        return springDataRepository.findByPerformerName(performerName);
    }

    @Override
    public void deleteById(Long id) {
        springDataRepository.deleteById(id);
    }

    @Override
    public boolean existsById(Long id) {
        return springDataRepository.existsById(id);
    }

}
