package com.projetoavatar.api.entity;

import com.projetoavatar.api.enums.Elemento;

import java.util.Set;

public class Combatente {

    public Combatente(Set<Habilidade> habilidades, String nome, Elemento elemento) {
        this.habilidades = habilidades;
        this.nome = nome;
        this.elemento = elemento;
    }

    private Set<Habilidade> habilidades;
    private String nome;
    private Elemento elemento;


    public void setHabilidades(Set<Habilidade> habilidades) {
        this.habilidades = habilidades;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Elemento getElemento() {
        return elemento;
    }

    public void setElemento(Elemento elemento) {
        this.elemento = elemento;
    }
}
