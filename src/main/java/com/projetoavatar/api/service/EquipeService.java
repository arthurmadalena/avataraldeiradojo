package com.projetoavatar.api.service;

import java.util.List;

import com.projetoavatar.api.Exception.ApiException;
import com.projetoavatar.api.controller.DTOs.LutadorRequest;
import com.projetoavatar.api.controller.DTOs.LutadorResponse;
import com.projetoavatar.api.entity.Lutador;
import com.projetoavatar.api.enums.Habilidade;
import com.projetoavatar.api.validate.ValidadorEquipe;
import com.projetoavatar.api.controller.DTOs.EquipeRequest;
import com.projetoavatar.api.controller.DTOs.EquipeResponse;
import com.projetoavatar.api.entity.Equipe;
import com.projetoavatar.api.repository.EquipeRepository;
import com.projetoavatar.api.repository.LutadorRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class EquipeService {
    private final EquipeRepository equipes;
    private final LutadorRepository lutadores;
    private final ValidadorEquipe validador;

    public EquipeService(EquipeRepository equipes, LutadorRepository lutadores, ValidadorEquipe validador) {
        this.equipes = equipes;
        this.lutadores = lutadores;
        this.validador = validador;
    }

    public EquipeResponse criar(String chave, EquipeRequest req) {
        validador.validar(req);
        if (!req.teamKey().equals(chave))
            throw  new ApiException(HttpStatus.FORBIDDEN, "X-Team-Key diferente do teamKey");
        if (equipes.existsByTeamKey(req.teamKey()))
            throw new ApiException(HttpStatus.CONFLICT, "teamKey ja cadastrada");

        Equipe equipe = new Equipe(req.nomeEquipe(), req.teamKey());
        req.lutadores().forEach(l -> equipe.adicionar(novoLutador(l)));
        return EquipeResponse.de(equipes.save(equipe));
    }

    @Transactional(readOnly = true)
    public List<EquipeResponse> listar() {
        return equipes.findAll().stream().map(EquipeResponse::de).toList();
    }

    @Transactional(readOnly = true)
    public EquipeResponse buscar(Long id) {
        return EquipeResponse.de(equipe(id));
    }

    @Transactional(readOnly = true)
    public LutadorResponse buscarLutador(Long id) {
        return LutadorResponse.de(lutador(id));
    }

    public LutadorResponse atualizar(Long id, String chave, LutadorRequest req) {
        Lutador lutador = lutador(id);
        autorizar(lutador.getEquipe(), chave);
        validador.validar(req);
        lutador.setNome(req.nome());
        lutador.setElemento(req.elemento());
        lutador.setHabilidades(req.habilidades());
        lutador.setOrdemCombate(req.ordemCombate());
        return LutadorResponse.de(lutador);
    }

    public LutadorResponse atualizarOrdem(Long id, String chave, List<Habilidade> ordem) {
        Lutador lutador = lutador(id);
        autorizar(lutador.getEquipe(), chave);
        if (!validador.ordemValida(ordem))
            throw new ApiException(HttpStatus.UNPROCESSABLE_CONTENT, "Ordem precisa de 3 habilidades diferentes");
        lutador.setOrdemCombate(ordem);
        return LutadorResponse.de(lutador);
    }

    public LutadorResponse adicionar(Long equipeId, String chave, LutadorRequest req) {
        Equipe equipe = equipe(equipeId);
        autorizar(equipe, chave);
        if (equipe.getLutadores().size() >= 3)
            throw new ApiException(HttpStatus.UNPROCESSABLE_CONTENT, "A equipe ja tem 3 lutadores");
        validador.validar(req);
        Lutador novo = novoLutador(req);
        equipe.adicionar(novo);
        lutadores.save(novo);
        return LutadorResponse.de(novo);
    }

    public void removerLutador(Long id, String chave) {
        Lutador lutador = lutador(id);
        autorizar(lutador.getEquipe(), chave);
        // orphanRemoval apaga do banco
        lutador.getEquipe().getLutadores().remove(lutador);
    }

    public void removerEquipe(Long id, String chave) {
        Equipe equipe = equipe(id);
        autorizar(equipe, chave);
        equipes.delete(equipe);
    }

    private Lutador novoLutador(LutadorRequest r) {
        return new Lutador(r.nome(), r.elemento(), r.habilidades(), r.ordemCombate());
    }

    private Equipe equipe(Long id) {
        return equipes.findById(id)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Equipe nao encontrada"));
    }

    private Lutador lutador(Long id) {
        return lutadores.findById(id)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Lutador nao encontrado"));
    }

    private void autorizar(Equipe e, String chave) {
        if (!e.getTeamKey().equals(chave))
            throw new ApiException(HttpStatus.FORBIDDEN, "Chave nao confere");
    }
}