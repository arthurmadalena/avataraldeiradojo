package com.projetoavatar.api.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "equipes")
@NoArgsConstructor
@AllArgsConstructor
@Data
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

    public Equipe(String nome, String s) {
    }

    public boolean adicionar(Lutador lutador){
        if(lutadores.size() >= 3){
            return false;
        }
        lutadores.add(lutador);
        return true;
    }
}
