package com.finsight.finsight.services;

import com.finsight.finsight.dto.ContaCreateDTO;
import com.finsight.finsight.dto.ContaResponseDTO;
import com.finsight.finsight.entidades.Conta;
import com.finsight.finsight.entidades.Cliente;
import com.finsight.finsight.entidades.Tipo;
import com.finsight.finsight.repository.ContaRepository;
import com.finsight.finsight.repository.ClienteRepository;
import com.finsight.finsight.repository.TipoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import static org.springframework.http.HttpStatus.*;

@Service
@RequiredArgsConstructor
public class ContaService {

    private final ContaRepository contaRepository;
    private final ClienteRepository clienteRepository;
    private final TipoRepository tipoRepository;

    public ContaResponseDTO criar(ContaCreateDTO dto) {

        Cliente cliente = clienteRepository.findById(dto.getClienteId())
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Cliente não encontrado"));

        Tipo tipo = tipoRepository.findById(dto.getTipoId())
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Tipo não encontrado"));

        Conta conta = new Conta();
        conta.setCliente(cliente);
        conta.setTipo(tipo);
        conta.setNomeBanco(dto.getNomeBanco());

        Conta salva = contaRepository.save(conta);

        return toDTO(salva);
    }

    public List<ContaResponseDTO> listar() {
        return contaRepository.findAll().stream()
                .map(this::toDTO)
                .toList();
    }

    public ContaResponseDTO buscar(Long id) {
        Conta conta = contaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Conta não encontrada"));

        return toDTO(conta);
    }

    public void deletar(Long id) {
        if (!contaRepository.existsById(id)) {
            throw new ResponseStatusException(NOT_FOUND, "Conta não encontrada");
        }
        contaRepository.deleteById(id);
    }

    private ContaResponseDTO toDTO(Conta conta) {
        ContaResponseDTO dto = new ContaResponseDTO();
        dto.setIdConta(conta.getIdConta());
        dto.setNomeBanco(conta.getNomeBanco());
        dto.setClienteId(conta.getCliente().getId());
        dto.setTipoId(conta.getTipo().getIdTipo());
        return dto;
    }
}