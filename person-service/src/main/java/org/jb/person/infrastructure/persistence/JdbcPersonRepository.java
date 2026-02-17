package org.jb.person.infrastructure.persistence;

import org.jb.person.domain.model.Person;
import org.jb.person.domain.repository.PersonRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
class JdbcPersonRepository implements PersonRepository {

    private final SpringDataPersonRepository springDataRepository;

    JdbcPersonRepository(SpringDataPersonRepository springDataRepository) {
        this.springDataRepository = springDataRepository;
    }

    @Override
    public Person save(Person person) {
        return springDataRepository.save(person);
    }

    @Override
    public Optional<Person> findById(Long id) {
        return springDataRepository.findById(id);
    }

    @Override
    public List<Person> findAll() {
        List<Person> persons = new ArrayList<>();
        springDataRepository.findAll().forEach(persons::add);
        return persons;
    }

    @Override
    public List<Person> findByName(String name) {
        return springDataRepository.findByName(name);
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
