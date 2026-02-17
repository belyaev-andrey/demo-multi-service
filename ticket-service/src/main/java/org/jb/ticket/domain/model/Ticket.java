package org.jb.ticket.domain.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Table(schema = "ticket", name = "tickets")
public class Ticket {

    @Id
    private Long id;
    private String eventName;
    private String performerName;
    private String venue;
    private LocalDateTime eventDate;
    private BigDecimal price;
    private Integer seatNumber;
    private Long personId;

    public Ticket() {
    }

    public Ticket(Long id, String eventName, String performerName, String venue,
                  LocalDateTime eventDate, BigDecimal price, Integer seatNumber, Long personId) {
        this.id = id;
        this.eventName = eventName;
        this.performerName = performerName;
        this.venue = venue;
        this.eventDate = eventDate;
        this.price = price;
        this.seatNumber = seatNumber;
        this.personId = personId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEventName() {
        return eventName;
    }

    public void setEventName(String eventName) {
        this.eventName = eventName;
    }

    public String getPerformerName() {
        return performerName;
    }

    public void setPerformerName(String performerName) {
        this.performerName = performerName;
    }

    public String getVenue() {
        return venue;
    }

    public void setVenue(String venue) {
        this.venue = venue;
    }

    public LocalDateTime getEventDate() {
        return eventDate;
    }

    public void setEventDate(LocalDateTime eventDate) {
        this.eventDate = eventDate;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Integer getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(Integer seatNumber) {
        this.seatNumber = seatNumber;
    }

    public Long getPersonId() {
        return personId;
    }

    public void setPersonId(Long personId) {
        this.personId = personId;
    }

}
