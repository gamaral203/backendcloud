package com.frota.controller;

import com.frota.model.Motorista;
import com.frota.service.MotoristaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/motoristas")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class MotoristaController {

    private final MotoristaService service;

    @GetMapping
    public ResponseEntity<List<Motorista>> listar(@RequestParam(required = false) Motorista.StatusMotorista status) {
        if (status != null) return ResponseEntity.ok(service.listarPorStatus(status));
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Motorista> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<Motorista> criar(@Valid @RequestBody Motorista motorista) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.salvar(motorista));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Motorista> atualizar(@PathVariable Long id, @Valid @RequestBody Motorista motorista) {
        return ResponseEntity.ok(service.atualizar(id, motorista));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
