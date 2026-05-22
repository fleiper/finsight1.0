// package com.finsight.finsight.entidades;

// import jakarta.persistence.*;
// import lombok.AllArgsConstructor;
// import lombok.Data;
// import lombok.NoArgsConstructor;

// import java.math.BigDecimal;
// import java.time.LocalDate;


// public class Valor {

// @Entity
// @Data
// @NoArgsConstructor
// @AllArgsConstructor
// public class Transferencia {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long id;

//     private String titulo;
//     private BigDecimal valor;
//     private LocalDate dataTransacao;
//     private String descricao;
//     private String tipoTransacao;
//     private String tipoGasto;
//     private String categoria;

//     private Integer quantParcelas;

//     @ManyToOne
//     @JoinColumn(name = "cliente_id", nullable = false)
//     private Cliente cliente;
// }
// }