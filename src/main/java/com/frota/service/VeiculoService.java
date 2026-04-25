package com.frota.service;

import com.frota.exception.BusinessException;
import com.frota.exception.ResourceNotFoundException;
import com.frota.model.Veiculo;
import com.frota.repository.VeiculoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class VeiculoService {

    private final VeiculoRepository repository;

    public List<Veiculo> listarTodos() {
        return repository.findAll();
    }

    public Veiculo buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Veículo não encontrado com id: " + id));
    }

    public Veiculo buscarPorPlaca(String placa) {
        return repository.findByPlaca(placa)
                .orElseThrow(() -> new ResourceNotFoundException("Veículo não encontrado com placa: " + placa));
    }

    public List<Veiculo> listarPorStatus(Veiculo.StatusVeiculo status) {
        return repository.findByStatus(status);
    }

    public Veiculo salvar(Veiculo veiculo) {
        if (veiculo.getId() == null && repository.existsByPlaca(veiculo.getPlaca())) {
            throw new BusinessException("Já existe um veículo cadastrado com a placa: " + veiculo.getPlaca());
        }
        return repository.save(veiculo);
    }

    public Veiculo atualizar(Long id, Veiculo dados) {
        Veiculo veiculo = buscarPorId(id);
        veiculo.setModelo(dados.getModelo());
        veiculo.setMarca(dados.getMarca());
        veiculo.setAno(dados.getAno());
        veiculo.setCor(dados.getCor());
        veiculo.setStatus(dados.getStatus());
        veiculo.setTipo(dados.getTipo());
        veiculo.setQuilometragemAtual(dados.getQuilometragemAtual());
        veiculo.setVencimentoCnh(dados.getVencimentoCnh());
        veiculo.setVencimentoSeguro(dados.getVencimentoSeguro());
        veiculo.setVencimentoIpva(dados.getVencimentoIpva());
        veiculo.setObservacoes(dados.getObservacoes());
        return repository.save(veiculo);
    }

    public void deletar(Long id) {
        Veiculo veiculo = buscarPorId(id);
        repository.delete(veiculo);
    }

    @Transactional(readOnly = true)
    public long contarPorStatus(Veiculo.StatusVeiculo status) {
        return repository.countByStatus(status);
    }
}
