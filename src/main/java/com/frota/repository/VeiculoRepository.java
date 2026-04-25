package com.frota.repository;

import com.frota.model.Veiculo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface VeiculoRepository extends JpaRepository<Veiculo, Long> {
    Optional<Veiculo> findByPlaca(String placa);
    List<Veiculo> findByStatus(Veiculo.StatusVeiculo status);
    List<Veiculo> findByTipo(Veiculo.TipoVeiculo tipo);
    boolean existsByPlaca(String placa);

    @Query("SELECT COUNT(v) FROM Veiculo v WHERE v.status = :status")
    long countByStatus(Veiculo.StatusVeiculo status);
}
