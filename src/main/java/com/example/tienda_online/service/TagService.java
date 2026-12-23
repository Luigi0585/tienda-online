package com.example.tienda_online.service;

import org.springframework.stereotype.Service;
import java.util.List;
import com.example.tienda_online.model.Tag;
import com.example.tienda_online.repository.TagRepository;

@Service
public class TagService {

    private final TagRepository repository;

    public TagService(TagRepository repository) {
        this.repository = repository;
    }

    public List<Tag> obtenerTodos() {
        return repository.findAll();
    }

    public Tag obtenerPorId(Long id) {
        // Si el id no existe, devolverá null
        return repository.findById(id).orElse(null);
    }

    public Tag guardar(Tag etiqueta) {
        return repository.save(etiqueta);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}