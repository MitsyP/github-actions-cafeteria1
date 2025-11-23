package com.example.arysu.services;

import com.example.arysu.entities.Categoria;
import com.example.arysu.repositories.CategoriaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;
import java.util.Objects;

@Service
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    @Transactional(readOnly = true)
    public List<Categoria> listarCategorias() {
        return categoriaRepository.findAll();
    }

    @Transactional(readOnly = true)
    @SuppressWarnings("null")
    public Optional<Categoria> buscarPorId(Long id) {
        return categoriaRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public Optional<Categoria> buscarPorNombre(String nombre) {
        return categoriaRepository.findByNombreIgnoreCase(nombre);
    }

    @Transactional
    public Categoria guardarCategoria(Categoria categoria) {
        if (categoriaRepository.existsByNombreIgnoreCase(categoria.getNombre())) {
            throw new IllegalArgumentException("La categoría '" + categoria.getNombre() + "' ya existe.");
        }
        return categoriaRepository.save(categoria);
    }

    @Transactional
    public Categoria actualizarCategoria(Categoria categoria) {
        Long id = categoria.getId();
        if (id == null || !categoriaRepository.existsById(id)) {
            throw new IllegalArgumentException("La categoría a actualizar no existe o su ID es nulo.");
        }
        Optional<Categoria> existingCategoryWithName = categoriaRepository.findByNombreIgnoreCase(categoria.getNombre());
        if (existingCategoryWithName.isPresent() && !Objects.equals(existingCategoryWithName.get().getId(), id)) {
            throw new IllegalArgumentException("Ya existe otra categoría con el nombre '" + categoria.getNombre() + "'.");
        }
        return categoriaRepository.save(categoria);
    }

    @Transactional
    @SuppressWarnings("null")
    public void eliminarCategoria(Long id) {
        if (!categoriaRepository.existsById(id)) {
            throw new IllegalArgumentException("La categoría con ID " + id + " no existe.");
        }
        categoriaRepository.deleteById(id);
    }
}