package com.projetoavatar.api.controller;

import java.util.List;

import com.projetoavatar.api.controller.DTOs.EquipeRequest;
import com.projetoavatar.api.controller.DTOs.EquipeResponse;
import com.projetoavatar.api.controller.DTOs.LutadorRequest;
import com.projetoavatar.api.controller.DTOs.LutadorResponse;
import com.projetoavatar.api.enums.Habilidade;
import com.projetoavatar.api.service.EquipeService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class EquipeController {
    private static final String KEY = "X-Team-Key";
    private final EquipeService service;

    public EquipeController(EquipeService service) {
        this.service = service;
    }

    @PostMapping("/equipes")
    @ResponseStatus(HttpStatus.CREATED)
    public EquipeResponse criar(@RequestHeader(KEY) String chave, @RequestBody EquipeRequest req) {
        return service.criar(req.teamKey(), req);
    }

    @GetMapping("/equipes")
    public List<EquipeResponse> listar() {
        return service.listar();
    }

    @GetMapping("/equipes/{id}")
    public EquipeResponse buscar(@PathVariable("id") Long id) {
        return service.buscar(id);
    }

    @GetMapping("/equipes/{id}/lutadores")
    public List<LutadorResponse> lutadores(@PathVariable("id") Long id) {
        return service.buscar(id).lutadores();
    }

    @GetMapping("/lutadores/{id}")
    public LutadorResponse lutador(@PathVariable("id") Long id) {
        return service.buscarLutador(id);
    }

    @PutMapping("/lutadores/{id}")
    public LutadorResponse atualizar(@PathVariable("id") Long id, @RequestHeader(KEY) String chave,
                                     @RequestBody LutadorRequest req) {
        return service.atualizar(id, chave, req);
    }

    @PutMapping("/lutadores/{id}/ordem-combate")
    public LutadorResponse ordem(@PathVariable("id") Long id, @RequestHeader(KEY) String chave,
                                 @RequestBody List<Habilidade> ordem) {
        return service.atualizarOrdem(id, chave, ordem);
    }

    @PostMapping("/equipes/{id}/lutadores")
    @ResponseStatus(HttpStatus.CREATED)
    public LutadorResponse adicionar(@PathVariable("id") Long id, @RequestHeader(KEY) String chave,
                                     @RequestBody LutadorRequest req) {
        return service.adicionar(id, chave, req);
    }

    @DeleteMapping("/lutadores/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removerLutador(@PathVariable("id") Long id, @RequestHeader(KEY) String chave) {
        service.removerLutador(id, chave);
    }

    @DeleteMapping("/equipes/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removerEquipe(@PathVariable("id") Long id, @RequestHeader(KEY) String chave) {
        service.removerEquipe(id, chave);
    }
}