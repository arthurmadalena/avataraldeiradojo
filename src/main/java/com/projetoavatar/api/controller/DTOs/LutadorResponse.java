package com.projetoavatar.api.controller.DTOs;

import com.projetoavatar.api.entity.Lutador;
import com.projetoavatar.api.enums.Elemento;
import com.projetoavatar.api.enums.Habilidade;

import java.util.EnumMap;
import java.util.Map;

public record LutadorResponse(Long id, String nome, Elemento elemento,
                              Map<Habilidade, Integer> habilidades) {
    public static LutadorResponse de(Lutador l) {
        Map<Habilidade, Integer> copia = new EnumMap<>(Habilidade.class);
        copia.putAll(l.getHabilidades());
        return new LutadorResponse(l.getId(), l.getNome(), l.getElemento(), copia);
    }
}

