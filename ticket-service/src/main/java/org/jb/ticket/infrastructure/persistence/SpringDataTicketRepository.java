package org.jb.ticket.infrastructure.persistence;

import org.jb.ticket.domain.model.Ticket;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;

interface SpringDataTicketRepository extends CrudRepository<Ticket, Long> {

    @Query("SELECT * FROM ticket.tickets WHERE performer_name ILIKE '%' || :performerName || '%'")
    List<Ticket> findByPerformerName(@Param("performerName") String performerName);

}
