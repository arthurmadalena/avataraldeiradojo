package com.projetoavatar.api.service;

import com.projetoavatar.api.controller.DTOs.EquipeRequest;
import com.projetoavatar.api.controller.DTOs.LutadorRequest;
import com.projetoavatar.api.enums.Habilidade;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class ArenaClient {

    private final RestClient restClient;

    public ArenaClient(@Value("${arena.url}") String arenaUrl) {
        this.restClient = RestClient.builder()
                .baseUrl(arenaUrl)
                .defaultHeader("ngrok-skip-browser-warning", "true")
                .build();
    }

    public String enviarEquipe(EquipeRequest equipe) {
        return restClient.post()
                .uri("/api/equipes")
                .header("X-Team-Key", equipe.teamKey())
                .body(equipe)
                .retrieve()
                .body(String.class);
    }

    public String atualizarLutador(Long arenaId, String teamKey, LutadorRequest lutador) {
        return restClient.put()
                .uri("/api/lutadores/{id}", arenaId)
                .header("X-Team-Key", teamKey)
                .body(lutador)
                .retrieve()
                .body(String.class);
    }

    public String atualizarOrdemCombate(Long arenaId, String teamKey, List<Habilidade> ordem) {
        return restClient.put()
                .uri("/api/lutadores/{id}/ordem-combate", arenaId)
                .header("X-Team-Key", teamKey)
                .body(ordem)
                .retrieve()
                .body(String.class);
    }
}