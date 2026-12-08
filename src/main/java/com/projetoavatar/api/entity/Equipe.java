package com.projetoavatar.api.entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "equipes")
public class Equipe {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;
    @Column(name = "team_key", unique = true, nullable = false)
    private String teamKey;
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "equipe_id")
    private List<Lutador> lutadores = new ArrayList<>();
    @Column (name = "nome_equipe", nullable = false)
    private String nome;

    public Equipe() {
    }

    public Equipe(Long id, String teamKey, List<Lutador> lutadores, String nome) {
        this.id = id;
        this.teamKey = teamKey;
        this.lutadores = lutadores;
        this.nome = nome;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTeamKey() {
        return teamKey;
    }

    public void setTeamKey(String teamKey) {
        this.teamKey = teamKey;
    }

    public List<Lutador> getLutadores() {
        return lutadores;
    }

    public void setLutadores(List<Lutador> lutadores) {
        this.lutadores = lutadores;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public boolean adicionar(Lutador lutador){
        if(lutadores.size() >= 3){
            return false;
        }
        lutadores.add(lutador);
        return true;
    }
}
