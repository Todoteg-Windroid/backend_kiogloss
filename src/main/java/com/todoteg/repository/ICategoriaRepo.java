package com.todoteg.repository;

import java.util.List;
import java.util.Optional;

import com.todoteg.models.Categoria;
import com.todoteg.models.Producto;

public interface ICategoriaRepo {
    Categoria findByName(String nombre);
    List<Categoria> findAll();
    Optional<Categoria> findById(Long id);
    Categoria save(Categoria categoria);
    boolean update(Categoria categoria);
    boolean deleteById(Long id);
    List<Categoria> findByProductoId(Long productoId);
}