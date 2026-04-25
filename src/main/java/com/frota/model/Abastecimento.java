package com.frota.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "abastecimentos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Abastecimento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "veiculo_id", nullable = false)
    private Veiculo veiculo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "motorista_id")
    private Motorista motorista;

    @NotNull
    @Column(nullable = false)
    private LocalDateTime dataHora;

    @NotNull
    @Column(nullable = false)
    private Double litros;

    @NotNull
    @Column(nullable = false)
    private Double valorLitro;

    @Column(nullable = false)
    private Double valorTotal;

    @Enumerated(EnumType.STRING)
    private TipoCombustivel tipoCombustivel;

    private Double quilometragem;

    @Column(length = 200)
    private String posto;

    @Column(length = 300)
    private String observacoes;

    @PrePersist
    @PreUpdate
    public void calcularTotal() {
        if (litros != null && valorLitro != null) {
            this.valorTotal = litros * valorLitro;
        }
    }

    public enum TipoCombustivel {
        GASOLINA, ETANOL, DIESEL, GNV, ELETRICO
    }
}
