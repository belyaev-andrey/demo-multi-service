package org.jb.person.infrastructure.mapper;

import org.jb.person.domain.model.Person;
import org.jb.person.interfaces.rest.dto.PersonDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface PersonMapper {

    PersonDto toDto(Person person);

    Person toEntity(PersonDto dto);

    List<PersonDto> toDtoList(List<Person> persons);

}
