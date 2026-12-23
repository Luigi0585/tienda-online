package com.example.tienda_online.service;

import org.springframework.stereotype.Service;
import java.util.List;
import com.example.tienda_online.model.Role;
import com.example.tienda_online.repository.RoleRepository;

@Service
public class RoleService {

    private final RoleRepository repository;

    public RoleService(RoleRepository repository) {
        this.repository = repository;
    }

    public List<Role> obtenerTodos() {
        return repository.findAll();
    }

    public Role obtenerPorId(Long id) {
        // Si el id no existe, devolverá null
        return repository.findById(id).orElse(null);
    }

    public Role guardar(Role rol) {
        return repository.save(rol);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}