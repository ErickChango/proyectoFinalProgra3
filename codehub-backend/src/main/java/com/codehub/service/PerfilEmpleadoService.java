package com.codehub.service;

import com.codehub.model.Empleado;
import com.codehub.model.PerfilEmpleado;
import com.codehub.repository.EmpleadoRepository;
import com.codehub.repository.PerfilEmpleadoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PerfilEmpleadoService {

    private final PerfilEmpleadoRepository perfilRepository;
    private final EmpleadoRepository empleadoRepository;

    public List<PerfilEmpleado> findAll() {
        return perfilRepository.findAll();
    }

    public PerfilEmpleado findById(Long id) {
        return perfilRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Perfil no encontrado con id: " + id));
    }

    public PerfilEmpleado save(PerfilEmpleado perfil) {
        Long empleadoId = perfil.getEmpleado().getId();
        Empleado empleado = empleadoRepository.findById(empleadoId)
                .orElseThrow(() -> new RuntimeException("Empleado no encontrado con id: " + empleadoId));
        perfil.setEmpleado(empleado);
        return perfilRepository.save(perfil);
    }

    public PerfilEmpleado update(Long id, PerfilEmpleado perfil) {
        PerfilEmpleado existing = findById(id);
        existing.setBiografia(perfil.getBiografia());
        existing.setLinkedin(perfil.getLinkedin());
        existing.setTelefono(perfil.getTelefono());
        existing.setTecnologias(perfil.getTecnologias());
        return perfilRepository.save(existing);
    }

    public void delete(Long id) {
        findById(id);
        perfilRepository.deleteById(id);
    }

    public PerfilEmpleado findByEmpleadoId(Long empleadoId) {
        return perfilRepository.findByEmpleadoId(empleadoId)
                .orElseThrow(() -> new RuntimeException("Perfil no encontrado para empleado: " + empleadoId));
    }
}
