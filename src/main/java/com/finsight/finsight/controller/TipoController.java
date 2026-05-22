package com.finsight.finsight.controller;

import com.finsight.finsight.entidades.Tipo;
import com.finsight.finsight.services.TipoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tipos")
@RequiredArgsConstructor
public class TipoController {

    private final TipoService service;

    @PostMapping
    public ResponseEntity<Tipo> criar(@RequestBody Tipo tipo) {
        return ResponseEntity.status(201).body(service.criar(tipo));
    }

    @GetMapping
    public ResponseEntity<List<Tipo>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Tipo> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscar(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Tipo> atualizar(@PathVariable Long id, @RequestBody Tipo tipo) {
        return ResponseEntity.ok(service.atualizar(id, tipo));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}