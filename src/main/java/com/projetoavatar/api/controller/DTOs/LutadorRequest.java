package com.projetoavatar.api.controller.DTOs;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.projetoavatar.api.enums.Elemento;
import com.projetoavatar.api.enums.Habilidade;

import java.util.List;
import java.util.Map;

public record LutadorRequest(@JsonProperty("nome") String nome, Elemento elemento, Map<Habilidade, Integer> habilidades, List<Habilidade> ordemCombate) {
}
