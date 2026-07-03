package com.codehub.service;

import com.codehub.model.Cliente;
import com.codehub.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public List<Cliente> findAll() {
        return clienteRepository.findAll();
    }

    public Cliente findById(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con id: " + id));
    }

    public Cliente save(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    public Cliente update(Long id, Cliente cliente) {
        Cliente existing = findById(id);
        existing.setNombre(cliente.getNombre());
        existing.setEmail(cliente.getEmail());
        existing.setTelefono(cliente.getTelefono());
        existing.setEmpresa(cliente.getEmpresa());
        return clienteRepository.save(existing);
    }

    public void delete(Long id) {
        findById(id);
        clienteRepository.deleteById(id);
    }

    public List<Cliente> findByEmpresa(String empresa) {
        return clienteRepository.findByEmpresaContainingIgnoreCase(empresa);
    }
}
