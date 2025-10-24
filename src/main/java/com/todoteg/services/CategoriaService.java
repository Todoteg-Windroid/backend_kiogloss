package com.todoteg.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.todoteg.models.Producto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.todoteg.models.Categoria;
import com.todoteg.repository.ICategoriaRepo;

@Service
public class CategoriaService {
    
    @Autowired
    private ICategoriaRepo categoriaRepo;

    @Transactional
    public Categoria crear(Categoria categoria) {
        Categoria categoriaDB = categoriaRepo.findByName(categoria.getNombre());

        if(categoriaDB != null) {
            return categoria;
        }

        return categoriaRepo.save(categoria);
    }
    
    @Transactional
    public Categoria actualizar(Categoria categoria) {
        // Verificar que la categoría existe
        if(!categoriaRepo.findById(categoria.getId()).isPresent()) {
            throw new RuntimeException("Categoría no encontrada con ID: " + categoria.getId());
        }
        
        categoriaRepo.update(categoria);
        return categoriaRepo.findById(categoria.getId()).orElse(categoria);
    }
    
    @Transactional
    public void eliminar(Long id) {
        // Verificar que la categoría existe
        if(!categoriaRepo.findById(id).isPresent()) {
            throw new RuntimeException("Categoría no encontrada con ID: " + id);
        }
        
        categoriaRepo.deleteById(id);
    }

    public Categoria buscarPorNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            return null;
        }

        return categoriaRepo.findByName(nombre);
    }
    
    public List<Categoria> listarTodas() {
        return categoriaRepo.findAll();
    }
    
    public Optional<Categoria> obtenerPorId(Long id) {
        return categoriaRepo.findById(id);
    }
    
    public List<Categoria> obtenerPorProductoId(Long productoId) {
        return categoriaRepo.findByProductoId(productoId);
    }
    
    public boolean existeCategoria(Long id) {
        return categoriaRepo.findById(id).isPresent();
    }
    
    @Transactional
    public List<Categoria> crearVarias(List<Categoria> categorias) {
        for(Categoria categoria : categorias) {
            categoriaRepo.save(categoria);
        }
        return categorias;
    }
}
