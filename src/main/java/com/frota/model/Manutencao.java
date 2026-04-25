package com.frota.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "manutencoes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Manutencao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "veiculo_id", nullable = false)
    private Veiculo veiculo;

    @NotNull
    @Column(nullable = false)
    private LocalDate dataEntrada;

    private LocalDate dataSaida;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoManutencao tipo;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusManutencao status;

    @Column(nullable = false, length = 300)
    private String descricao;

    @Column(length = 200)
    private String oficina;

    private Double custo;

    private Double quilometragem;

    private LocalDate proximaManutencao;

    @Column(length = 500)
    private String pecasTrocadas;

    @Column(length = 500)
    private String observacoes;

    public enum TipoManutencao {
        PREVENTIVA, CORRETIVA, REVISAO, PNEU, OLEO, FREIOS, OUTRO
    }

    public enum StatusManutencao {
        AGENDADA, EM_ANDAMENTO, CONCLUIDA, CANCELADA
    }
}
