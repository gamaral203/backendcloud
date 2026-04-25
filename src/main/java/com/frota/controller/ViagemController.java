package com.frota.controller;

import com.frota.model.Viagem;
import com.frota.service.ViagemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/viagens")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ViagemController {

    private final ViagemService service;

    @GetMapping
    public ResponseEntity<List<Viagem>> listar(@RequestParam(required = false) Viagem.StatusViagem status) {
        if (status != null) return ResponseEntity.ok(service.listarPorStatus(status));
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Viagem> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<Viagem> criar(
            @RequestBody Viagem viagem,
            @RequestParam Long veiculoId,
            @RequestParam Long motoristaId) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.salvar(viagem, veiculoId, motoristaId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Viagem> atualizar(@PathVariable Long id, @RequestBody Viagem viagem) {
        return ResponseEntity.ok(service.atualizar(id, viagem));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/km-total")
    public ResponseEntity<Double> kmTotal() {
        return ResponseEntity.ok(service.totalKmPercorridos());
    }
}
