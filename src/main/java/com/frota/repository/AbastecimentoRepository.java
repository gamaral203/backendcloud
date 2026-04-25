package com.frota.repository;

import com.frota.model.Abastecimento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface AbastecimentoRepository extends JpaRepository<Abastecimento, Long> {
    List<Abastecimento> findByVeiculoId(Long veiculoId);
    List<Abastecimento> findByMotoristaId(Long motoristaId);

    @Query("SELECT SUM(a.valorTotal) FROM Abastecimento a WHERE a.dataHora BETWEEN :inicio AND :fim")
    Double totalGastoAbastecimento(@Param("inicio") LocalDateTime inicio, @Param("fim") LocalDateTime fim);

    @Query("SELECT SUM(a.litros) FROM Abastecimento a WHERE a.veiculo.id = :veiculoId")
    Double totalLitrosPorVeiculo(@Param("veiculoId") Long veiculoId);

    List<Abastecimento> findByDataHoraBetween(LocalDateTime inicio, LocalDateTime fim);
}
