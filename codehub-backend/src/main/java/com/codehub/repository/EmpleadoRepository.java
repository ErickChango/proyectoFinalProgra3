package com.codehub.repository;

import com.codehub.model.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmpleadoRepository extends JpaRepository<Empleado, Long> {

    List<Empleado> findByCargoContainingIgnoreCase(String cargo);

    List<Empleado> findBySalarioGreaterThanEqual(Double salario);

    ////---------------------------JOINS---------------------------////

    List<Empleado> findByProyectosId(Long proyectoId);

    List<Empleado> findByProyectosClienteId(Long clienteId);
}
