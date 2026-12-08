package com.projetoavatar.api.repository;

import com.projetoavatar.api.entity.Equipe;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

// Garanta que <Equipe, Long> esteja declarado aqui
public interface EquipeRepository extends JpaRepository<Equipe, Long> {

    // Especifique Optional<Equipe> no retorno
    Optional<Equipe> findByTeamKey(String teamKey);
}