package com.projetoavatar.api.validate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.projetoavatar.api.Exception.ApiException;
import com.projetoavatar.api.controller.DTOs.EquipeRequest;
import com.projetoavatar.api.controller.DTOs.LutadorRequest;
import com.projetoavatar.api.enums.Habilidade;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

@Component
public class ValidadorEquipe {
    private static final Set<Integer> VALORES = Set.of(50, 60, 70, 85, 100);

    public void validar(EquipeRequest e) {
        exigir(e.nomeEquipe() != null && !e.nomeEquipe().isBlank(), "Nome da equipe obrigatorio");
        exigir(e.teamKey() != null && e.teamKey().length() >= 4 && e.teamKey().length() <= 40,
                "teamKey deve ter de 4 a 40 caracteres");
        exigir(e.lutadores() != null && e.lutadores().size() == 3, "A equipe deve ter exatamente 3 lutadores");
        e.lutadores().forEach(this::validar);
    }

    public void validar(LutadorRequest l) {
        exigir(l != null && l.nome() != null && !l.nome().isBlank(), "Nome do lutador obrigatorio");
        exigir(l.elemento() != null, "Elemento obrigatorio");
        exigir(l.habilidades() != null && l.habilidades().size() == 5
                        && new HashSet<>(l.habilidades().values()).equals(VALORES),
                "Use as 5 habilidades com 50, 60, 70, 85 e 100, sem repetir");
        exigir(ordemValida(l.ordemCombate()), "Ordem de combate precisa de 3 habilidades diferentes");
    }

    public boolean ordemValida(List<Habilidade> ordem) {
        return ordem != null && ordem.size() == 3
                && ordem.stream().allMatch(h -> h != null)
                && new HashSet<>(ordem).size() == 3;
    }

    private void exigir(boolean condicao, String mensagem) {
        if (!condicao) throw new ApiException(HttpStatus.BAD_REQUEST, mensagem);
    }
}
