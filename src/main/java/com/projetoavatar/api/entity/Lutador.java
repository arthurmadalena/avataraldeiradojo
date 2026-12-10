package com.projetoavatar.api.entity;

import com.projetoavatar.api.enums.Elemento;
import com.projetoavatar.api.enums.Habilidade;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Entity
@Table(name = "tb_lutador")
@AllArgsConstructor
@Getter@Setter
@Data
public class Lutador {

    private static final Set<Integer> VALORES_PERMITIDOS = Set.of(50, 60, 70, 85, 100);

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome_lutador", nullable = false)
    private String nome;

    @Enumerated(EnumType.STRING)
    private Elemento elemento;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "equipe_id", nullable = false)
    private Equipe equipe;

    @ElementCollection
    @CollectionTable(name = "lutador_habilidades", joinColumns = @JoinColumn(name = "lutador_id"))
    @MapKeyEnumerated(EnumType.STRING)
    @MapKeyColumn(name = "habilidade", length = 20)
    @Column(name = "valor", nullable = false)
    private Map<Habilidade, Integer> habilidades = new HashMap<>();

    @ElementCollection
    @CollectionTable(name = "lutador_ordem_combate", joinColumns = @JoinColumn(name = "lutador_id"))
    @Enumerated(EnumType.STRING)
    @OrderColumn(name = "posicao")
    @Column(name = "habilidade", length = 20)
    private List<Habilidade> ordemCombate = new ArrayList<>();

    public Lutador(String nome, Elemento elemento, Map<Habilidade, Integer> habilidades, List<Habilidade> habilidades1) {
    }

    public boolean definirHabilidade(Habilidade habilidade, int valor) {
        if (!VALORES_PERMITIDOS.contains(valor) || habilidades.containsValue(valor)) {
            return false;
        }
        habilidades.put(habilidade, valor);
        return true;
    }

}