package com.frota.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "veiculos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Veiculo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false, length = 100)
    private String modelo;

    @NotBlank
    @Column(nullable = false, length = 50)
    private String marca;

    @NotNull
    @Column(nullable = false)
    private Integer ano;

    @NotBlank
    @Column(nullable = false, unique = true, length = 10)
    private String placa;

    @Column(length = 30)
    private String cor;

    @Column(length = 50)
    private String renavam;

    @Column(length = 50)
    private String chassi;

    private Double quilometragemAtual;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusVeiculo status;

    @Enumerated(EnumType.STRING)
    private TipoVeiculo tipo;

    private LocalDate dataAquisicao;

    private LocalDate vencimentoCnh;
    private LocalDate vencimentoSeguro;
    private LocalDate vencimentoIpva;

    @Column(length = 500)
    private String observacoes;

    @OneToMany(mappedBy = "veiculo", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Abastecimento> abastecimentos;

    @OneToMany(mappedBy = "veiculo", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Manutencao> manutencoes;

    @OneToMany(mappedBy = "veiculo", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Viagem> viagens;

    public enum StatusVeiculo {
        DISPONIVEL, EM_USO, EM_MANUTENCAO, INATIVO
    }

    public enum TipoVeiculo {
        CARRO, CAMINHAO, VAN, MOTO, ONIBUS, OUTRO
    }
}
