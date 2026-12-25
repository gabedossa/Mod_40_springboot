package br.com.ebac.vendasautomoveis.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "marcas")
@Getter
@Setter
@NoArgsConstructor
public class Marca {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 100)
    private String nome;

    @Column(name = "ano_fundacao", nullable = false)
    private Integer anoFundacao;

    @ElementCollection
    @CollectionTable(name = "marca_modelos", joinColumns = @JoinColumn(name = "marca_id"))
    @Column(name = "modelo", nullable = false, length = 100)
    private List<String> modelos = new ArrayList<>();
}
