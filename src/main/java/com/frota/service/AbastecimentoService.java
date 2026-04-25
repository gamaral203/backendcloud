package com.frota.service;

import com.frota.exception.ResourceNotFoundException;
import com.frota.model.Abastecimento;
import com.frota.model.Motorista;
import com.frota.model.Veiculo;
import com.frota.repository.AbastecimentoRepository;
import com.frota.repository.MotoristaRepository;
import com.frota.repository.VeiculoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class AbastecimentoService {

    private final AbastecimentoRepository repository;
    private final VeiculoRepository veiculoRepository;
    private final MotoristaRepository motoristaRepository;

    public List<Abastecimento> listarTodos() {
        return repository.findAll();
    }

    public Abastecimento buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Abastecimento não encontrado com id: " + id));
    }

    public List<Abastecimento> listarPorVeiculo(Long veiculoId) {
        return repository.findByVeiculoId(veiculoId);
    }

    public Abastecimento salvar(Abastecimento abastecimento, Long veiculoId, Long motoristaId) {
        Veiculo veiculo = veiculoRepository.findById(veiculoId)
                .orElseThrow(() -> new ResourceNotFoundException("Veículo não encontrado"));
        abastecimento.setVeiculo(veiculo);

        if (motoristaId != null) {
            Motorista motorista = motoristaRepository.findById(motoristaId)
                    .orElseThrow(() -> new ResourceNotFoundException("Motorista não encontrado"));
            abastecimento.setMotorista(motorista);
        }

        // Atualiza quilometragem do veículo se informada
        if (abastecimento.getQuilometragem() != null) {
            veiculo.setQuilometragemAtual(abastecimento.getQuilometragem());
            veiculoRepository.save(veiculo);
        }

        return repository.save(abastecimento);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public Double totalGastoMes() {
        LocalDateTime inicio = LocalDateTime.now().withDayOfMonth(1).withHour(0).withMinute(0);
        LocalDateTime fim = LocalDateTime.now();
        Double total = repository.totalGastoAbastecimento(inicio, fim);
        return total != null ? total : 0.0;
    }
}
