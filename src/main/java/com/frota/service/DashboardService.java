package com.frota.service;

import com.frota.model.Veiculo;
import com.frota.model.Motorista;
import com.frota.model.Viagem;
import com.frota.model.Manutencao;
import com.frota.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class DashboardService {

    private final VeiculoRepository veiculoRepository;
    private final MotoristaRepository motoristaRepository;
    private final AbastecimentoRepository abastecimentoRepository;
    private final ManutencaoRepository manutencaoRepository;
    private final ViagemRepository viagemRepository;

    public Map<String, Object> getDashboard() {
        Map<String, Object> data = new HashMap<>();

        // Veículos
        data.put("totalVeiculos", veiculoRepository.count());
        data.put("veiculosDisponiveis", veiculoRepository.countByStatus(Veiculo.StatusVeiculo.DISPONIVEL));
        data.put("veiculosEmUso", veiculoRepository.countByStatus(Veiculo.StatusVeiculo.EM_USO));
        data.put("veiculosManutencao", veiculoRepository.countByStatus(Veiculo.StatusVeiculo.EM_MANUTENCAO));

        // Motoristas
        data.put("totalMotoristas", motoristaRepository.count());
        data.put("motoristasAtivos", motoristaRepository.findByStatus(Motorista.StatusMotorista.ATIVO).size());

        // Viagens
        data.put("totalViagens", viagemRepository.count());
        data.put("viagensEmAndamento", viagemRepository.countByStatus(Viagem.StatusViagem.EM_ANDAMENTO));
        data.put("totalKmPercorridos", viagemRepository.totalKmPercorridos() != null ? viagemRepository.totalKmPercorridos() : 0.0);

        // Manutenções
        data.put("manutencoesPendentes", manutencaoRepository.findByStatus(Manutencao.StatusManutencao.EM_ANDAMENTO).size());
        data.put("totalCustoManutencao", manutencaoRepository.totalCustoManutencoes() != null ? manutencaoRepository.totalCustoManutencoes() : 0.0);

        return data;
    }
}
