package com.projetoavatar.api.controller.DTOs;
import java.util.List;

public record EquipeRequest(String nome, String teamKey, List<LutadorRequest> lutadores) {
}
