package com.codehub.controller;

import com.codehub.model.PerfilEmpleado;
import com.codehub.service.PerfilEmpleadoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/perfiles-empleado")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class PerfilEmpleadoController {

    private final PerfilEmpleadoService perfilService;

    @GetMapping
    public ResponseEntity<List<PerfilEmpleado>> getAll() {
        return ResponseEntity.ok(perfilService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PerfilEmpleado> getById(@PathVariable Long id) {
        return ResponseEntity.ok(perfilService.findById(id));
    }

    @PostMapping
    public ResponseEntity<PerfilEmpleado> create(@Valid @RequestBody PerfilEmpleado perfil) {
        return ResponseEntity.status(HttpStatus.CREATED).body(perfilService.save(perfil));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PerfilEmpleado> update(@PathVariable Long id, @Valid @RequestBody PerfilEmpleado perfil) {
        return ResponseEntity.ok(perfilService.update(id, perfil));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        perfilService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/empleado/{empleadoId}")
    public ResponseEntity<PerfilEmpleado> getByEmpleadoId(@PathVariable Long empleadoId) {
        return ResponseEntity.ok(perfilService.findByEmpleadoId(empleadoId));
    }
}
