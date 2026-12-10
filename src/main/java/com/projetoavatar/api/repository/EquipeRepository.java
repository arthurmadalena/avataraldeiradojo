package com.projetoavatar.api.repository;

import com.projetoavatar.api.entity.Equipe;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EquipeRepository extends JpaRepository<Equipe, Long> {
    boolean existsByTeamKey(String teamKey);
}