package org.jb.person.interfaces.rest;

import jakarta.validation.Valid;
import org.jb.person.application.service.PersonService;
import org.jb.person.domain.model.Person;
import org.jb.person.infrastructure.mapper.PersonMapper;
import org.jb.person.interfaces.rest.dto.PersonDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/persons")
public class PersonController {

    private final PersonService personService;
    private final PersonMapper personMapper;

    public PersonController(PersonService personService, PersonMapper personMapper) {
        this.personService = personService;
        this.personMapper = personMapper;
    }

    @PostMapping
    public ResponseEntity<PersonDto> createPerson(@Valid @RequestBody PersonDto personDto) {
        Person person = personMapper.toEntity(personDto);
        Person created = personService.createPerson(person);
        return ResponseEntity.status(HttpStatus.CREATED).body(personMapper.toDto(created));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PersonDto> updatePerson(@PathVariable Long id, @Valid @RequestBody PersonDto personDto) {
        Person person = personMapper.toEntity(personDto);
        Person updated = personService.updatePerson(id, person);
        return ResponseEntity.ok(personMapper.toDto(updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePerson(@PathVariable Long id) {
        personService.deletePerson(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<PersonDto>> getAllPersons() {
        List<Person> persons = personService.getAllPersons();
        return ResponseEntity.ok(personMapper.toDtoList(persons));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PersonDto> getPersonById(@PathVariable Long id) {
        Person person = personService.getPersonById(id);
        return ResponseEntity.ok(personMapper.toDto(person));
    }

    @GetMapping("/search")
    public ResponseEntity<List<PersonDto>> getPersonsByName(@RequestParam String name) {
        List<Person> persons = personService.getPersonsByName(name);
        return ResponseEntity.ok(personMapper.toDtoList(persons));
    }

}
