package com.codehub.repository;

import com.codehub.model.PerfilEmpleado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PerfilEmpleadoRepository extends JpaRepository<PerfilEmpleado, Long> {

    ////---------------------------JOINS---------------------------////

    Optional<PerfilEmpleado> findByEmpleadoId(Long empleadoId);
}
