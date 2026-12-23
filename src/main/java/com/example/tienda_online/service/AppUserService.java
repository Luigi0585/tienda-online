package com.example.tienda_online.service;

import org.springframework.stereotype.Service;
import java.util.List;
import com.example.tienda_online.model.AppUser;
import com.example.tienda_online.repository.AppUserRepository;

@Service
public class AppUserService {

    private final AppUserRepository repository;

    public AppUserService(AppUserRepository repository) {
        this.repository = repository;
    }

    public List<AppUser> obtenerTodos() {
        return repository.findAll();
    }

    public AppUser obtenerPorId(Long id) {
        // Si el id no existe, devolverá null
        return repository.findById(id).orElse(null);
    }

    public AppUser guardar(AppUser appUser) {
        return repository.save(appUser);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}