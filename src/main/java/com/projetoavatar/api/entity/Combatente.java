package com.projetoavatar.api.entity;

import com.projetoavatar.api.enums.Elemento;
import com.projetoavatar.api.enums.Habilidade;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Entity
@Table(name="combatente")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Combatente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private Set<Habilidade> habilidades;

    @Column(name = "nome_combatente", nullable = false)
    private String nome;

    @Enumerated(EnumType.STRING)
    private Elemento elemento;
}
