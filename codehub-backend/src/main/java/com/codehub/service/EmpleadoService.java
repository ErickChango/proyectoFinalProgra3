package com.codehub.service;

import com.codehub.model.Empleado;
import com.codehub.repository.EmpleadoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmpleadoService {

    private final EmpleadoRepository empleadoRepository;

    public List<Empleado> findAll() {
        return empleadoRepository.findAll();
    }

    public Empleado findById(Long id) {
        return empleadoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Empleado no encontrado con id: " + id));
    }

    public Empleado save(Empleado empleado) {
        return empleadoRepository.save(empleado);
    }

    public Empleado update(Long id, Empleado empleado) {
        Empleado existing = findById(id);
        existing.setNombre(empleado.getNombre());
        existing.setCargo(empleado.getCargo());
        existing.setEmail(empleado.getEmail());
        existing.setSalario(empleado.getSalario());
        return empleadoRepository.save(existing);
    }

    public void delete(Long id) {
        findById(id);
        empleadoRepository.deleteById(id);
    }

    public List<Empleado> findByCargo(String cargo) {
        return empleadoRepository.findByCargoContainingIgnoreCase(cargo);
    }

    public List<Empleado> findBySalarioMinimo(Double salario) {
        return empleadoRepository.findBySalarioGreaterThanEqual(salario);
    }

    public List<Empleado> findByProyecto(Long proyectoId) {
        return empleadoRepository.findByProyectosId(proyectoId);
    }
}
