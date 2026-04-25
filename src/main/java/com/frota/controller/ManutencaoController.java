package com.frota.controller;

import com.frota.model.Manutencao;
import com.frota.service.ManutencaoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/manutencoes")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ManutencaoController {

    private final ManutencaoService service;

    @GetMapping
    public ResponseEntity<List<Manutencao>> listar(@RequestParam(required = false) Manutencao.StatusManutencao status) {
        if (status != null) return ResponseEntity.ok(service.listarPorStatus(status));
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Manutencao> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @GetMapping("/veiculo/{veiculoId}")
    public ResponseEntity<List<Manutencao>> listarPorVeiculo(@PathVariable Long veiculoId) {
        return ResponseEntity.ok(service.listarPorVeiculo(veiculoId));
    }

    @PostMapping
    public ResponseEntity<Manutencao> criar(
            @RequestBody Manutencao manutencao,
            @RequestParam Long veiculoId) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.salvar(manutencao, veiculoId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Manutencao> atualizar(@PathVariable Long id, @RequestBody Manutencao manutencao) {
        return ResponseEntity.ok(service.atualizar(id, manutencao));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
