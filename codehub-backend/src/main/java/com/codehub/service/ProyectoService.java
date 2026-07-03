package com.codehub.service;

import com.codehub.model.Cliente;
import com.codehub.model.Empleado;
import com.codehub.model.Proyecto;
import com.codehub.repository.ClienteRepository;
import com.codehub.repository.EmpleadoRepository;
import com.codehub.repository.ProyectoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProyectoService {

    private final ProyectoRepository proyectoRepository;
    private final ClienteRepository clienteRepository;
    private final EmpleadoRepository empleadoRepository;

    public List<Proyecto> findAll() {
        return proyectoRepository.findAll();
    }

    public Proyecto findById(Long id) {
        return proyectoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Proyecto no encontrado con id: " + id));
    }

    public Proyecto save(Proyecto proyecto) {
        Long clienteId = proyecto.getCliente().getId();
        Cliente cliente = clienteRepository.findById(clienteId)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con id: " + clienteId));
        proyecto.setCliente(cliente);

        if (proyecto.getEmpleados() != null && !proyecto.getEmpleados().isEmpty()) {
            List<Empleado> empleados = new ArrayList<>();
            for (Empleado e : proyecto.getEmpleados()) {
                Empleado empleado = empleadoRepository.findById(e.getId())
                        .orElseThrow(() -> new RuntimeException("Empleado no encontrado con id: " + e.getId()));
                empleados.add(empleado);
            }
            proyecto.setEmpleados(empleados);
        }
        return proyectoRepository.save(proyecto);
    }

    public Proyecto update(Long id, Proyecto proyecto) {
        Proyecto existing = findById(id);
        existing.setNombre(proyecto.getNombre());
        existing.setDescripcion(proyecto.getDescripcion());
        existing.setEstado(proyecto.getEstado());
        existing.setFechaInicio(proyecto.getFechaInicio());
        existing.setFechaFin(proyecto.getFechaFin());
        existing.setPresupuesto(proyecto.getPresupuesto());

        if (proyecto.getCliente() != null && proyecto.getCliente().getId() != null) {
            Cliente cliente = clienteRepository.findById(proyecto.getCliente().getId())
                    .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
            existing.setCliente(cliente);
        }

        if (proyecto.getEmpleados() != null) {
            List<Empleado> empleados = new ArrayList<>();
            for (Empleado e : proyecto.getEmpleados()) {
                Empleado empleado = empleadoRepository.findById(e.getId())
                        .orElseThrow(() -> new RuntimeException("Empleado no encontrado con id: " + e.getId()));
                empleados.add(empleado);
            }
            existing.setEmpleados(empleados);
        }
        return proyectoRepository.save(existing);
    }

    public void delete(Long id) {
        findById(id);
        proyectoRepository.deleteById(id);
    }

    public List<Proyecto> findByEstado(String estado) {
        return proyectoRepository.findByEstadoOrderByNombreAsc(estado);
    }

    public List<Proyecto> findByCliente(Long clienteId) {
        return proyectoRepository.findByClienteId(clienteId);
    }

    public List<Proyecto> findByEmpleado(Long empleadoId) {
        return proyectoRepository.findByEmpleadosId(empleadoId);
    }

    public List<Proyecto> findAllForReport() {
        return proyectoRepository.findAll();
    }
}
