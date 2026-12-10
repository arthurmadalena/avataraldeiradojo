package com.projetoavatar.api.controller.DTOs;

import com.projetoavatar.api.entity.Equipe;

import java.util.List;

public record EquipeResponse(Long id, String nome, List<LutadorResponse> lutadores) {
    public static EquipeResponse de(Equipe e) {
        return new EquipeResponse(e.getId(), e.getNomeEquipe(),
                e.getLutadores().stream().map(LutadorResponse::de).toList());
    }
}