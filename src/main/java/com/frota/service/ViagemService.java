package com.frota.service;

import com.frota.exception.BusinessException;
import com.frota.exception.ResourceNotFoundException;
import com.frota.model.Motorista;
import com.frota.model.Veiculo;
import com.frota.model.Viagem;
import com.frota.repository.MotoristaRepository;
import com.frota.repository.VeiculoRepository;
import com.frota.repository.ViagemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ViagemService {

    private final ViagemRepository repository;
    private final VeiculoRepository veiculoRepository;
    private final MotoristaRepository motoristaRepository;

    public List<Viagem> listarTodos() {
        return repository.findAll();
    }

    public Viagem buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Viagem não encontrada com id: " + id));
    }

    public List<Viagem> listarPorStatus(Viagem.StatusViagem status) {
        return repository.findByStatus(status);
    }

    public Viagem salvar(Viagem viagem, Long veiculoId, Long motoristaId) {
        Veiculo veiculo = veiculoRepository.findById(veiculoId)
                .orElseThrow(() -> new ResourceNotFoundException("Veículo não encontrado"));

        if (veiculo.getStatus() == Veiculo.StatusVeiculo.EM_MANUTENCAO) {
            throw new BusinessException("Veículo está em manutenção e não pode ser utilizado.");
        }

        Motorista motorista = motoristaRepository.findById(motoristaId)
                .orElseThrow(() -> new ResourceNotFoundException("Motorista não encontrado"));

        viagem.setVeiculo(veiculo);
        viagem.setMotorista(motorista);

        if (viagem.getStatus() == Viagem.StatusViagem.EM_ANDAMENTO) {
            veiculo.setStatus(Veiculo.StatusVeiculo.EM_USO);
            veiculoRepository.save(veiculo);
        }

        return repository.save(viagem);
    }

    public Viagem atualizar(Long id, Viagem dados) {
        Viagem viagem = buscarPorId(id);
        viagem.setOrigem(dados.getOrigem());
        viagem.setDestino(dados.getDestino());
        viagem.setFinalidade(dados.getFinalidade());
        viagem.setDataChegada(dados.getDataChegada());
        viagem.setKmInicial(dados.getKmInicial());
        viagem.setKmFinal(dados.getKmFinal());
        viagem.setCustoTotal(dados.getCustoTotal());
        viagem.setObservacoes(dados.getObservacoes());

        Viagem.StatusViagem statusAnterior = viagem.getStatus();
        viagem.setStatus(dados.getStatus());

        // Ao concluir, libera o veículo
        if (dados.getStatus() == Viagem.StatusViagem.CONCLUIDA && statusAnterior == Viagem.StatusViagem.EM_ANDAMENTO) {
            Veiculo veiculo = viagem.getVeiculo();
            veiculo.setStatus(Veiculo.StatusVeiculo.DISPONIVEL);
            if (dados.getKmFinal() != null) {
                veiculo.setQuilometragemAtual(dados.getKmFinal());
            }
            veiculoRepository.save(veiculo);
        }

        return repository.save(viagem);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public Double totalKmPercorridos() {
        Double total = repository.totalKmPercorridos();
        return total != null ? total : 0.0;
    }
}
