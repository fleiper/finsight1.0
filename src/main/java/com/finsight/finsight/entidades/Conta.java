package com.finsight.finsight.entidades;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "contas")
public class Conta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idConta;

    @ManyToOne
    @JoinColumn(name = "id_cliente", nullable = false)
    private Cliente cliente;

    @ManyToOne
    @JoinColumn(name = "id_tipo", nullable = false)
    private Tipo tipo;

    @Column(nullable = false)
    private String nomeBanco;
}