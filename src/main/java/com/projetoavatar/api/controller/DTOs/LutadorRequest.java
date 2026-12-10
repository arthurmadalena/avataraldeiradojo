package com.projetoavatar.api.controller.DTOs;

import com.projetoavatar.api.enums.Elemento;
import com.projetoavatar.api.enums.Habilidade;

import java.util.List;
import java.util.Map;

public record LutadorRequest(String nome, Elemento elemento, Map<Habilidade, Integer> habilidades, List<Habilidade> ordemCombate) {
}
