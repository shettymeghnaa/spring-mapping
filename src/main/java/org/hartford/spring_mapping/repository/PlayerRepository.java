package org.hartford.spring_mapping.repository;

import org.hartford.spring_mapping.model.Player;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlayerRepository extends JpaRepository<Player, Long> {
}
