package com.maria.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "usuarios")
@Data
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false) // Obligatorio en BD
    private String nombre;

    @Column(nullable = false, unique = true) // Obligatorio y único
    private String email;

    @Column(nullable = false) // Obligatorio
    private String password;

    private String rol;
}