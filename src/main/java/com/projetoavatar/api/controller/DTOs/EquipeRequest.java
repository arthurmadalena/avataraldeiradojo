package com.projetoavatar.api.controller.DTOs;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public record EquipeRequest(@JsonProperty("nome") String nomeEquipe, String teamKey, List<LutadorRequest> lutadores) {
}
