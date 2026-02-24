package org.hartford.spring_mapping.repository;

import org.hartford.spring_mapping.model.Team;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TeamRepository extends JpaRepository<Team, Long> {
}
