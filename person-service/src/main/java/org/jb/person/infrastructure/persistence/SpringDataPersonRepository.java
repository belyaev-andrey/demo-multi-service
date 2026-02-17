package org.jb.person.infrastructure.persistence;

import org.jb.person.domain.model.Person;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;

interface SpringDataPersonRepository extends CrudRepository<Person, Long> {

    @Query("SELECT * FROM person.persons WHERE first_name ILIKE '%' || :name || '%' OR last_name ILIKE '%' || :name || '%'")
    List<Person> findByName(@Param("name") String name);

}
