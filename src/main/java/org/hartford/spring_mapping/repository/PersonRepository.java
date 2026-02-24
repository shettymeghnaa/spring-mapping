package org.hartford.spring_mapping.repository;

import org.hartford.spring_mapping.model.Person;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonRepository extends JpaRepository<Person,Long> {
}
