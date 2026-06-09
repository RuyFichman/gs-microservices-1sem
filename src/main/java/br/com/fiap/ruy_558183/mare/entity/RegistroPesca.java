package br.com.fiap.ruy_558183.mare.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "tb_registro_pesca")
@Getter
@Setter
@NoArgsConstructor
public class RegistroPesca {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_registro")
    private Long id;

    @Column(name = "descricao_especie", nullable = false, length = 100)
    private String especieCapturada;

    @Column(name = "descricao_local", nullable = false, length = 150)
    private String localPesca;

    @Column(name = "peso_kg", nullable = false)
    private Double pesoTotalKg;

    @Column(name = "data_pesca", nullable = false)
    private LocalDate dataPesca;

    // calmo, moderado ou agitado
    @Column(name = "tipo_condicoes_mar", nullable = false, length = 20)
    private String condicoesMar;

    //Relacionamento N:1 -> varios registros pertencem a um pescador
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_pescador", nullable = false)
    private Pescador pescador;

}
