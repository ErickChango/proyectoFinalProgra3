package com.codehub.repository;

import com.codehub.model.Proyecto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProyectoRepository extends JpaRepository<Proyecto, Long> {

    List<Proyecto> findByEstadoOrderByNombreAsc(String estado);

    List<Proyecto> findByPresupuestoGreaterThanEqual(Double presupuesto);

    ////---------------------------JOINS---------------------------////

    List<Proyecto> findByClienteId(Long clienteId);

    List<Proyecto> findByEmpleadosId(Long empleadoId);

    List<Proyecto> findByClienteIdAndEstado(Long clienteId, String estado);
}
