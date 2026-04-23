package org.example.repository;

import org.example.entity.PlayerIndex;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PlayerIndexRepository extends JpaRepository<PlayerIndex, Integer> {

    void deleteByPlayerPlayerId(Integer playerId);
}