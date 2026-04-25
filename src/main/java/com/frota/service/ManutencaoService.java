package com.frota.service;

import com.frota.exception.ResourceNotFoundException;
import com.frota.model.Manutencao;
import com.frota.model.Veiculo;
import com.frota.repository.ManutencaoRepository;
import com.frota.repository.VeiculoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ManutencaoService {

    private final ManutencaoRepository repository;
    private final VeiculoRepository veiculoRepository;

    public List<Manutencao> listarTodos() {
        return repository.findAll();
    }

    public Manutencao buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Manutenção não encontrada com id: " + id));
    }

    public List<Manutencao> listarPorVeiculo(Long veiculoId) {
        return repository.findByVeiculoId(veiculoId);
    }

    public List<Manutencao> listarPorStatus(Manutencao.StatusManutencao status) {
        return repository.findByStatus(status);
    }

    public Manutencao salvar(Manutencao manutencao, Long veiculoId) {
        Veiculo veiculo = veiculoRepository.findById(veiculoId)
                .orElseThrow(() -> new ResourceNotFoundException("Veículo não encontrado"));
        manutencao.setVeiculo(veiculo);

        // Atualiza status do veículo
        if (manutencao.getStatus() == Manutencao.StatusManutencao.EM_ANDAMENTO) {
            veiculo.setStatus(Veiculo.StatusVeiculo.EM_MANUTENCAO);
            veiculoRepository.save(veiculo);
        } else if (manutencao.getStatus() == Manutencao.StatusManutencao.CONCLUIDA) {
            veiculo.setStatus(Veiculo.StatusVeiculo.DISPONIVEL);
            veiculoRepository.save(veiculo);
        }

        return repository.save(manutencao);
    }

    public Manutencao atualizar(Long id, Manutencao dados) {
        Manutencao m = buscarPorId(id);
        m.setDescricao(dados.getDescricao());
        m.setTipo(dados.getTipo());
        m.setStatus(dados.getStatus());
        m.setOficina(dados.getOficina());
        m.setCusto(dados.getCusto());
        m.setDataSaida(dados.getDataSaida());
        m.setProximaManutencao(dados.getProximaManutencao());
        m.setPecasTrocadas(dados.getPecasTrocadas());
        m.setObservacoes(dados.getObservacoes());

        // Atualiza status do veículo conforme manutenção
        Veiculo veiculo = m.getVeiculo();
        if (dados.getStatus() == Manutencao.StatusManutencao.CONCLUIDA) {
            veiculo.setStatus(Veiculo.StatusVeiculo.DISPONIVEL);
            veiculoRepository.save(veiculo);
        } else if (dados.getStatus() == Manutencao.StatusManutencao.EM_ANDAMENTO) {
            veiculo.setStatus(Veiculo.StatusVeiculo.EM_MANUTENCAO);
            veiculoRepository.save(veiculo);
        }

        return repository.save(m);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public Double totalCustos() {
        Double total = repository.totalCustoManutencoes();
        return total != null ? total : 0.0;
    }
}
