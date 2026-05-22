package com.finsight.finsight.services;

import com.finsight.finsight.entidades.Tipo;
import com.finsight.finsight.repository.TipoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TipoService {

    private final TipoRepository repository;

    public Tipo criar(Tipo tipo) {
        return repository.save(tipo);
    }

    public List<Tipo> listar() {
        return repository.findAll();
    }

    public Tipo buscar(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tipo não encontrado"));
    }

    public Tipo atualizar(Long id, Tipo novo) {
        Tipo tipo = buscar(id);

        tipo.setNome(novo.getNome());
        tipo.setSaldoAtual(novo.getSaldoAtual());
        tipo.setSaldoObjetivo(novo.getSaldoObjetivo());
        tipo.setDataLimite(novo.getDataLimite());

        return repository.save(tipo);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}