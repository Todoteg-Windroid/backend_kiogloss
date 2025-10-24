package com.todoteg.repository;

import java.util.List;
import java.util.Optional;

import com.todoteg.models.Categoria;

public interface ICategoriaRepo {
    List<Categoria> findAll();
    Optional<Categoria> findById(Long id);
    Categoria save(Categoria categoria);
    boolean update(Categoria categoria);
    boolean deleteById(Long id);
    List<Categoria> findByProductoId(Long productoId);
}