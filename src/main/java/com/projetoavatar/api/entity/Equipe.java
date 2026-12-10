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
    @OneToMany(mappedBy = "equipe", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Lutador> lutadores = new ArrayList<>();
    @Column (name = "nome_equipe", nullable = false)
    private String nomeEquipe;

    public Equipe(String nomeEquipe, String teamKey) {
        this.nomeEquipe = nomeEquipe;
        this.teamKey = teamKey;
    }

    public boolean adicionar(Lutador lutador) {
        if (lutadores.size() >= 3) {
            return false;
        }
        lutador.setEquipe(this);   // linha que faltava
        lutadores.add(lutador);
        return true;
    }
}
