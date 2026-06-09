package br.com.fiap.ruy_558183.mare.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "tb_pescador")
@Getter
@Setter
@NoArgsConstructor
public class Pescador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_pescador")
    private Long id;

    @Column(name = "nome_pescador", nullable = false, length = 100)
    private String nome;

    @Column(name = "pescador_email", nullable = false, length = 100, unique = true)
    private String email;


    // artesanal, esportivo ou comercial
    @Column(name = "tipo_modalidade", nullable = false, length = 20)
    private String modalidade;

    @Column(name = "numero_anos_experiencia", nullable = false)
    private Integer anosExperiencia;

    @Column(name = "data_cadastro", nullable = false)
    private LocalDate dataCadastro;

    // relacionamento 1:N -> um pescador tem vários registros de pesca
    @OneToMany(mappedBy = "pescador", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<RegistroPesca> registros = new ArrayList<>();

}
