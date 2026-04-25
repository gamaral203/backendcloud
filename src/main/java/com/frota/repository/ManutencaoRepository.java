package com.frota.repository;

import com.frota.model.Manutencao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ManutencaoRepository extends JpaRepository<Manutencao, Long> {
    List<Manutencao> findByVeiculoId(Long veiculoId);
    List<Manutencao> findByStatus(Manutencao.StatusManutencao status);
    List<Manutencao> findByTipo(Manutencao.TipoManutencao tipo);

    @Query("SELECT SUM(m.custo) FROM Manutencao m WHERE m.veiculo.id = :veiculoId")
    Double totalCustoPorVeiculo(Long veiculoId);

    @Query("SELECT SUM(m.custo) FROM Manutencao m")
    Double totalCustoManutencoes();
}
