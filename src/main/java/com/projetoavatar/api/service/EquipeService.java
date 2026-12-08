package com.projetoavatar.api.service;

import com.projetoavatar.api.controller.DTOs.EquipeRequest;
import com.projetoavatar.api.controller.DTOs.EquipeResponse;
import com.projetoavatar.api.entity.Equipe;
import com.projetoavatar.api.entity.Lutador;
import com.projetoavatar.api.repository.EquipeRepository;
import com.projetoavatar.api.repository.LutadorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EquipeService {

    private final EquipeRepository equipeRepository;
    private final LutadorRepository lutadorRepository;

    public EquipeService(EquipeRepository equipeRepository, LutadorRepository lutadorRepository) {
        this.equipeRepository = equipeRepository;
        this.lutadorRepository = lutadorRepository;
    }

    @Transactional
    public EquipeResponse criarEquipe(EquipeRequest equipe) {
        if (equipe.lutadores().size() > 3) {
            throw new IllegalArgumentException("A equipe não pode ter mais de 3 lutadores.");
        }
        equipeRepository.save(equipe);
    }

    @Transactional
    public Equipe adicionarLutadorNaEquipe(String teamKey, Long lutadorId) throws Throwable {
        Equipe equipe = equipeRepository.findByTeamKey(teamKey)
                .orElseThrow(() -> new RuntimeException("Equipe não encontrada"));

        Lutador lutador = lutadorRepository.findById(lutadorId)
                .orElseThrow(() -> new RuntimeException("Lutador não encontrado"));

        // Usa a regra de negócio que você já colocou na entidade
        boolean adicionado = equipe.adicionar(lutador);

        if (!adicionado) {
            throw new IllegalStateException("A equipe já atingiu o limite máximo de 3 lutadores.");
        }

        return equipeRepository.save(equipe);
    }
}
