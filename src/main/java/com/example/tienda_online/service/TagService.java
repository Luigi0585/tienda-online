package com.example.tienda_online.service;

import org.springframework.stereotype.Service;
import java.util.List;

import com.example.tienda_online.exception.BusinessException;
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

    public void delete(Long id) {
        Tag tag = repository.findById(id)
                .orElseThrow(() -> new BusinessException("Etiqueta no encontrada"));

        if (!tag.getProducts().isEmpty()) {
            throw new BusinessException("No se puede eliminar la etiqueta porque tiene productos asociados");
        }

        repository.delete(tag);
    }
}