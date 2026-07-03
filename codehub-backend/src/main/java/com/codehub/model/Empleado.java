package com.codehub.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.util.List;

// Entidad que representa a un empleado de CodeHub
// Lombok genera getters, setters y constructores automáticamente
@Entity
@Table(name = "empleados")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Empleado {

    // Id generado automáticamente por la base de datos
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Nombre obligatorio entre 3 y 100 caracteres
    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 3, max = 100)
    @Column(nullable = false, length = 100)
    private String nombre;

    // Cargo del empleado dentro de la empresa
    @NotBlank(message = "El cargo es obligatorio")
    @Column(nullable = false)
    private String cargo;

    // Email único y con formato válido
    @NotBlank(message = "El email es obligatorio")
    @Email(message = "Formato de email inválido")
    @Column(nullable = false, unique = true)
    private String email;

    // Salario debe ser mayor a 0
    @NotNull(message = "El salario es obligatorio")
    @DecimalMin(value = "0.01", message = "El salario debe ser mayor a 0")
    @Column(nullable = false)
    private Double salario;

    // Relación 1:1 con PerfilEmpleado
    // cascade ALL: si se elimina el empleado, se elimina su perfil también
    @OneToOne(mappedBy = "empleado", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private PerfilEmpleado perfil;

    // Relación N:M con Proyecto
    // @JsonIgnore evita el ciclo infinito al serializar el JSON
    @ManyToMany(mappedBy = "empleados", fetch = FetchType.LAZY)
    @JsonIgnore
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private List<Proyecto> proyectos;
}
