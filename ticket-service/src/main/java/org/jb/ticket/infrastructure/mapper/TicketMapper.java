package org.jb.ticket.infrastructure.mapper;

import org.jb.ticket.domain.model.Ticket;
import org.jb.ticket.interfaces.rest.dto.TicketDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface TicketMapper {

    TicketDto toDto(Ticket ticket);

    Ticket toEntity(TicketDto dto);

    List<TicketDto> toDtoList(List<Ticket> tickets);

}
