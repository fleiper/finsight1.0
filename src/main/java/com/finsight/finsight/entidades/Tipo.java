package com.finsight.finsight.entidades;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Entity
@Data
@Table(name = "tipos")
public class Tipo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idTipo;

    @Column(nullable = false)
    private String nome;

    @Column(precision = 19, scale = 2)
    private BigDecimal saldoObjetivo;

    @Column(precision = 19, scale = 2)
    private BigDecimal saldoAtual;

    private LocalDate dataLimite;

    @OneToMany(mappedBy = "tipo")
    @JsonIgnore
    private List<Conta> contas;
}