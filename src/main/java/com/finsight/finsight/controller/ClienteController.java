package com.finsight.finsight.controller;

import com.finsight.finsight.dto.ClienteCreateDTO;
import com.finsight.finsight.dto.ClienteLoginDTO;
import com.finsight.finsight.dto.ClienteResponseDTO;
import com.finsight.finsight.services.ClienteService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/clientes")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteService service;

    @PostMapping("/signup")
    public ResponseEntity<ClienteResponseDTO> cadastrar(
            @Valid @RequestBody ClienteCreateDTO dto
    ) {

        return ResponseEntity
                .status(201)
                .body(service.cadastrar(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClienteResponseDTO> buscar(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClienteResponseDTO> atualizar(
            @PathVariable Long id,
            @Valid @RequestBody ClienteCreateDTO dto
    ) {

        return ResponseEntity.ok(service.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(
            @PathVariable Long id
    ) {

        service.deletar(id);

        return ResponseEntity.noContent().build();
    }

    @PostMapping("/login")
    public ResponseEntity<ClienteResponseDTO> login(
            @Valid @RequestBody ClienteLoginDTO dto
    ) {

        return ResponseEntity.ok(service.login(dto));
    }
}