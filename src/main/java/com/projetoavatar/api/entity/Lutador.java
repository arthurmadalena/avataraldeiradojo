package com.projetoavatar.api.entity;

import com.projetoavatar.api.enums.Elemento;
import com.projetoavatar.api.enums.Habilidade;
import jakarta.persistence.*;
import lombok.*;
import org.aspectj.apache.bcel.generic.Type;

import java.util.HashMap;
import java.util.Map;

@Entity
@Table(name = "tb_lutador")
@NoArgsConstructor
@AllArgsConstructor
@Data
@Getter
@Setter
public class Lutador {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(name = "nome_lutador", nullable = false)
    private String nome;
    @Enumerated(EnumType.STRING)
    private Elemento elemento;

    @ElementCollection
    @CollectionTable(name = "lutador_habilidades", joinColumns = @JoinColumn(name = "lutador_id"))
    @MapKeyEnumerated(EnumType.STRING)
    @MapKeyColumn(name = "habilidades", length = 20)
    @Column(name = "valor", nullable = false)
    private Map<Habilidade, Integer> habilidades = new HashMap<>();
}

