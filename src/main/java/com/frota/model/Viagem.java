package com.frota.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "viagens")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Viagem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "veiculo_id", nullable = false)
    private Veiculo veiculo;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "motorista_id", nullable = false)
    private Motorista motorista;

    @Column(nullable = false, length = 200)
    private String origem;

    @Column(nullable = false, length = 200)
    private String destino;

    @Column(length = 300)
    private String finalidade;

    @NotNull
    @Column(nullable = false)
    private LocalDateTime dataPartida;

    private LocalDateTime dataChegada;

    private Double kmInicial;
    private Double kmFinal;
    private Double distanciaPercorrida;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusViagem status;

    private Double custoTotal;

    @Column(length = 500)
    private String observacoes;

    @PrePersist
    @PreUpdate
    public void calcularDistancia() {
        if (kmInicial != null && kmFinal != null && kmFinal > kmInicial) {
            this.distanciaPercorrida = kmFinal - kmInicial;
        }
    }

    public enum StatusViagem {
        AGENDADA, EM_ANDAMENTO, CONCLUIDA, CANCELADA
    }
}
