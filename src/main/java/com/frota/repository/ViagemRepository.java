package com.frota.repository;

import com.frota.model.Viagem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ViagemRepository extends JpaRepository<Viagem, Long> {
    List<Viagem> findByVeiculoId(Long veiculoId);
    List<Viagem> findByMotoristaId(Long motoristaId);
    List<Viagem> findByStatus(Viagem.StatusViagem status);

    @Query("SELECT SUM(v.distanciaPercorrida) FROM Viagem v WHERE v.status = 'CONCLUIDA'")
    Double totalKmPercorridos();

    @Query("SELECT COUNT(v) FROM Viagem v WHERE v.status = :status")
    long countByStatus(Viagem.StatusViagem status);
}
