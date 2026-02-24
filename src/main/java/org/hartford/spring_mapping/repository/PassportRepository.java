package org.hartford.spring_mapping.repository;

import org.hartford.spring_mapping.model.Passport;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PassportRepository extends JpaRepository<Passport,Long> {
}
