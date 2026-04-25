package com.frota.service;

import com.frota.exception.BusinessException;
import com.frota.exception.ResourceNotFoundException;
import com.frota.model.Motorista;
import com.frota.repository.MotoristaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class MotoristaService {

    private final MotoristaRepository repository;

    public List<Motorista> listarTodos() {
        return repository.findAll();
    }

    public Motorista buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Motorista não encontrado com id: " + id));
    }

    public List<Motorista> listarPorStatus(Motorista.StatusMotorista status) {
        return repository.findByStatus(status);
    }

    public Motorista salvar(Motorista motorista) {
        if (motorista.getId() == null && motorista.getCpf() != null
                && repository.existsByCpf(motorista.getCpf())) {
            throw new BusinessException("Já existe um motorista com o CPF: " + motorista.getCpf());
        }
        return repository.save(motorista);
    }

    public Motorista atualizar(Long id, Motorista dados) {
        Motorista motorista = buscarPorId(id);
        motorista.setNome(dados.getNome());
        motorista.setTelefone(dados.getTelefone());
        motorista.setEmail(dados.getEmail());
        motorista.setNumeroCnh(dados.getNumeroCnh());
        motorista.setCategoriaCnh(dados.getCategoriaCnh());
        motorista.setValidadeCnh(dados.getValidadeCnh());
        motorista.setStatus(dados.getStatus());
        motorista.setEndereco(dados.getEndereco());
        motorista.setObservacoes(dados.getObservacoes());
        return repository.save(motorista);
    }

    public void deletar(Long id) {
        Motorista motorista = buscarPorId(id);
        repository.delete(motorista);
    }
}
