// package com.finsight.finsight.entidades;

// import jakarta.persistence.*;
// import lombok.Data;
// import lombok.AllArgsConstructor;
// import lombok.NoArgsConstructor;

// import java.math.BigDecimal;
// import java.time.LocalDate;

// @Entity
// @Data
// @NoArgsConstructor
// @AllArgsConstructor
// @Table(name = "clientes", uniqueConstraints = {
//         @UniqueConstraint(columnNames = "email"),
//         @UniqueConstraint(columnNames = "cpf")
// })
// public class Categoria {
//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long id;

//     @Column(nullable = false)
//     private String nome;
   
//     @Column(nullable = false)
//     private String email;

//     @Column(nullable = false)
//     private String cpf;

//     @Column(nullable = false)
//     private String senha; // 🔥 NOVO
// }
