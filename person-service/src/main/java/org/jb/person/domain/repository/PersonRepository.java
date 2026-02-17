package org.jb.person.domain.repository;

import org.jb.person.domain.model.Person;

import java.util.List;
import java.util.Optional;

public interface PersonRepository {

    Person save(Person person);

    Optional<Person> findById(Long id);

    List<Person> findAll();

    List<Person> findByName(String name);

    void deleteById(Long id);

    boolean existsById(Long id);

}
