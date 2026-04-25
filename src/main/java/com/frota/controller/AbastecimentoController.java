package com.frota.controller;

import com.frota.model.Abastecimento;
import com.frota.service.AbastecimentoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/abastecimentos")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AbastecimentoController {

    private final AbastecimentoService service;

    @GetMapping
    public ResponseEntity<List<Abastecimento>> listar() {
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Abastecimento> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @GetMapping("/veiculo/{veiculoId}")
    public ResponseEntity<List<Abastecimento>> listarPorVeiculo(@PathVariable Long veiculoId) {
        return ResponseEntity.ok(service.listarPorVeiculo(veiculoId));
    }

    @PostMapping
    public ResponseEntity<Abastecimento> criar(
            @RequestBody Abastecimento abastecimento,
            @RequestParam Long veiculoId,
            @RequestParam(required = false) Long motoristaId) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.salvar(abastecimento, veiculoId, motoristaId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/total-mes")
    public ResponseEntity<Double> totalMes() {
        return ResponseEntity.ok(service.totalGastoMes());
    }
}
