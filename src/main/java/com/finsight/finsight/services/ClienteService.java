package com.finsight.finsight.services;

import com.finsight.finsight.dto.ClienteCreateDTO;
import com.finsight.finsight.dto.ClienteLoginDTO;
import com.finsight.finsight.dto.ClienteResponseDTO;
import com.finsight.finsight.entidades.Cliente;
import com.finsight.finsight.repository.ClienteRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository repository;
    private final PasswordEncoder passwordEncoder;

    public ClienteResponseDTO cadastrar(ClienteCreateDTO dto) {

        if (repository.existsByEmail(dto.getEmail())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Email já cadastrado"
            );
        }

        Cliente cliente = new Cliente();

        cliente.setUsername(dto.getUsername());
        cliente.setEmail(dto.getEmail());

        // senha criptografada
        cliente.setSenha(passwordEncoder.encode(dto.getSenha()));

        Cliente salvo = repository.save(cliente);

        return toResponseDTO(salvo);
    }

    public ClienteResponseDTO buscarPorId(Long id) {

        Cliente cliente = repository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Cliente não encontrado"
                        )
                );

        return toResponseDTO(cliente);
    }

    public ClienteResponseDTO atualizar(Long id, ClienteCreateDTO dto) {

        Cliente cliente = repository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Cliente não encontrado"
                        )
                );

        cliente.setUsername(dto.getUsername());
        cliente.setEmail(dto.getEmail());

        cliente.setSenha(passwordEncoder.encode(dto.getSenha()));

        return toResponseDTO(repository.save(cliente));
    }

    public ClienteResponseDTO login(ClienteLoginDTO dto) {

        Cliente cliente = repository.findByEmail(dto.getEmail())
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Email não encontrado"
                        )
                );

        boolean senhaCorreta = passwordEncoder.matches(
                dto.getSenha(),
                cliente.getSenha()
        );

        if (!senhaCorreta) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Senha inválida"
            );
        }

        ClienteResponseDTO response = toResponseDTO(cliente);

        response.setMessage("Login realizado com sucesso");

        return response;
    }

    public void deletar(Long id) {

        if (!repository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Cliente não encontrado"
            );
        }

        repository.deleteById(id);
    }

    private ClienteResponseDTO toResponseDTO(Cliente cliente) {

        ClienteResponseDTO dto = new ClienteResponseDTO();

        dto.setId(cliente.getId());
        dto.setUsername(cliente.getUsername());
        dto.setEmail(cliente.getEmail());

        return dto;
    }
}