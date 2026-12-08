package com.projetoavatar.api.service;

import com.projetoavatar.api.controller.DTOs.EquipeRequest;
import com.projetoavatar.api.controller.DTOs.LutadorRequest;
import com.projetoavatar.api.entity.Equipe;
import com.projetoavatar.api.entity.Lutador;
import com.projetoavatar.api.enums.Habilidade;
import com.projetoavatar.api.repository.EquipeRepository;
import com.projetoavatar.api.repository.LutadorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.HttpClientErrorException;

import java.util.List;

@Service
public class EquipeService {

    private final EquipeRepository equipeRepository;
    private final LutadorRepository lutadorRepository;
    private final ArenaClient arenaClient;

    public EquipeService(EquipeRepository equipeRepository,
                         LutadorRepository lutadorRepository,
                         ArenaClient arenaClient) {
        this.equipeRepository = equipeRepository;
        this.lutadorRepository = lutadorRepository;
        this.arenaClient = arenaClient;
    }

    @Transactional
    public Equipe criarEquipe(Equipe equipe) {
        if (equipe.getLutadores().size() > 3) {
            throw new IllegalArgumentException("A equipe não pode ter mais de 3 lutadores.");
        }
        return equipeRepository.save(equipe);
    }

    @Transactional
    public Equipe adicionarLutadorNaEquipe(String teamKey, Long lutadorId) {
        Equipe equipe = equipeRepository.findByTeamKey(teamKey)
                .orElseThrow(() -> new RuntimeException("Equipe não encontrada"));

        Lutador lutador = lutadorRepository.findById(lutadorId)
                .orElseThrow(() -> new RuntimeException("Lutador não encontrado"));

        boolean adicionado = equipe.adicionar(lutador);

        if (!adicionado) {
            throw new IllegalStateException("A equipe já atingiu o limite máximo de 3 lutadores.");
        }

        return equipeRepository.save(equipe);
    }

    @Transactional(readOnly = true)
    public String enviarParaArena(String teamKey) {
        Equipe equipe = equipeRepository.findByTeamKey(teamKey)
                .orElseThrow(() -> new RuntimeException("Equipe não encontrada"));

        var lutadores = equipe.getLutadores().stream()
                .map(l -> new LutadorRequest(
                        l.getNome(),
                        l.getElemento(),
                        l.getHabilidades(),
                        l.getOrdemCombate()))
                .toList();

        EquipeRequest request = new EquipeRequest(equipe.getNome(), equipe.getTeamKey(), lutadores);

        try {
            return arenaClient.enviarEquipe(request);
        } catch (HttpClientErrorException e) {
            throw new IllegalStateException(
                    "Arena recusou (" + e.getStatusCode() + "): " + e.getResponseBodyAsString());
        }
    }

    public String editarLutadorNaArena(Long arenaId, String teamKey, LutadorRequest dados) {
        try {
            return arenaClient.atualizarLutador(arenaId, teamKey, dados);
        } catch (HttpClientErrorException e) {
            throw new IllegalStateException(
                    "Arena recusou (" + e.getStatusCode() + "): " + e.getResponseBodyAsString());
        }
    }

    public String editarOrdemNaArena(Long arenaId, String teamKey, List<Habilidade> ordem) {
        try {
            return arenaClient.atualizarOrdemCombate(arenaId, teamKey, ordem);
        } catch (HttpClientErrorException e) {
            throw new IllegalStateException(
                    "Arena recusou (" + e.getStatusCode() + "): " + e.getResponseBodyAsString());
        }
    }
}