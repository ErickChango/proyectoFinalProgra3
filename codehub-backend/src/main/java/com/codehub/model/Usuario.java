package com.codehub.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

// Entidad para autenticación — guarda los usuarios del sistema
@Entity
@Table(name = "usuarios")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Nombre de usuario único para iniciar sesión
    @NotBlank
    @Column(nullable = false, unique = true, length = 50)
    private String username;

    // Contraseña encriptada con BCrypt
    @NotBlank
    @Column(nullable = false)
    private String password;

    @NotBlank
    @Email
    @Column(nullable = false, unique = true)
    private String email;

    // Rol del usuario: ADMIN tiene acceso total, USER solo lectura y creación
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Rol rol;

    // Dos roles disponibles en el sistema
    public enum Rol {
        ADMIN,
        USER
    }
}
