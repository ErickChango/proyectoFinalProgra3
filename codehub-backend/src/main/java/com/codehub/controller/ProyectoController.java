package com.codehub.controller;

import com.codehub.model.Proyecto;
import com.codehub.service.ProyectoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/proyectos")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class ProyectoController {

    private final ProyectoService proyectoService;

    @GetMapping
    public ResponseEntity<List<Proyecto>> getAll() {
        return ResponseEntity.ok(proyectoService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Proyecto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(proyectoService.findById(id));
    }

    @PostMapping
    public ResponseEntity<Proyecto> create(@Valid @RequestBody Proyecto proyecto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(proyectoService.save(proyecto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Proyecto> update(@PathVariable Long id, @Valid @RequestBody Proyecto proyecto) {
        return ResponseEntity.ok(proyectoService.update(id, proyecto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        proyectoService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/estado")
    public ResponseEntity<List<Proyecto>> getByEstado(@RequestParam String estado) {
        return ResponseEntity.ok(proyectoService.findByEstado(estado));
    }

    @GetMapping("/cliente/{clienteId}")
    public ResponseEntity<List<Proyecto>> getByCliente(@PathVariable Long clienteId) {
        return ResponseEntity.ok(proyectoService.findByCliente(clienteId));
    }

    @GetMapping("/empleado/{empleadoId}")
    public ResponseEntity<List<Proyecto>> getByEmpleado(@PathVariable Long empleadoId) {
        return ResponseEntity.ok(proyectoService.findByEmpleado(empleadoId));
    }
}
