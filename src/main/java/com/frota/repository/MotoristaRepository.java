package com.frota.repository;

import com.frota.model.Motorista;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface MotoristaRepository extends JpaRepository<Motorista, Long> {
    Optional<Motorista> findByCpf(String cpf);
    List<Motorista> findByStatus(Motorista.StatusMotorista status);
    boolean existsByCpf(String cpf);
}
