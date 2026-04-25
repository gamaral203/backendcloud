package com.frota.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "motoristas")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Motorista {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false, length = 100)
    private String nome;

    @Column(unique = true, length = 20)
    private String cpf;

    @Column(length = 20)
    private String telefone;

    @Column(length = 100)
    private String email;

    @Column(length = 20)
    private String numeroCnh;

    @Enumerated(EnumType.STRING)
    private CategoriaCnh categoriaCnh;

    private LocalDate validadeCnh;
    private LocalDate dataNascimento;
    private LocalDate dataAdmissao;

    @Column(length = 200)
    private String endereco;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusMotorista status;

    @Column(length = 500)
    private String observacoes;

    @OneToMany(mappedBy = "motorista", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Viagem> viagens;

    public enum CategoriaCnh {
        A, B, C, D, E, AB, AC, AD, AE
    }

    public enum StatusMotorista {
        ATIVO, INATIVO, AFASTADO
    }
}
