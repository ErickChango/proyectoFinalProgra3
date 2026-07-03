package com.codehub.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.*;

@Entity
@Table(name = "perfiles_empleado")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PerfilEmpleado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Size(max = 500)
    @Column(length = 500)
    private String biografia;

    @Size(max = 255)
    @Column(length = 255)
    private String linkedin;

    @Size(max = 255)
    @Column(length = 255)
    private String telefono;

    @Size(max = 100)
    @Column(length = 100)
    private String tecnologias;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "empleado_id", nullable = false, unique = true)
    @JsonIgnoreProperties({"perfil", "proyectos", "hibernateLazyInitializer"})
    private Empleado empleado;
}
