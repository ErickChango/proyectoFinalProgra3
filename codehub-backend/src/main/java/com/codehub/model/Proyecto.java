package com.codehub.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.util.List;

// Entidad principal del sistema — representa un proyecto de desarrollo
@Entity
@Table(name = "proyectos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Proyecto {

    // Id generado automáticamente
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Nombre del proyecto entre 3 y 150 caracteres
    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 3, max = 150)
    @Column(nullable = false, length = 150)
    private String nombre;

    @NotBlank(message = "La descripción es obligatoria")
    @Column(nullable = false)
    private String descripcion;

    // Estado del proyecto: En progreso, Completado, Pausado, Cancelado
    @NotBlank(message = "El estado es obligatorio")
    @Column(nullable = false)
    private String estado;

    @NotBlank(message = "La fecha de inicio es obligatoria")
    @Column(nullable = false)
    private String fechaInicio;

    @NotBlank(message = "La fecha de fin es obligatoria")
    @Column(nullable = false)
    private String fechaFin;

    // Presupuesto del proyecto en dólares, mayor a 0
    @NotNull(message = "El presupuesto es obligatorio")
    @DecimalMin(value = "0.01", message = "El presupuesto debe ser mayor a 0")
    @Column(nullable = false)
    private Double presupuesto;

    // Relación N:1 — muchos proyectos pertenecen a un cliente
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "cliente_id", nullable = false)
    @JsonIgnoreProperties({"proyectos", "hibernateLazyInitializer"})
    private Cliente cliente;

    // Relación N:M — un proyecto tiene varios empleados asignados
    // JPA crea la tabla intermedia "proyecto_empleado" automáticamente
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "proyecto_empleado",
        joinColumns = @JoinColumn(name = "proyecto_id"),
        inverseJoinColumns = @JoinColumn(name = "empleado_id")
    )
    @JsonIgnoreProperties({"proyectos", "perfil", "hibernateLazyInitializer"})
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private List<Empleado> empleados;
}
