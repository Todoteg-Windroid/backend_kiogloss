package com.todoteg.controllers;

import java.net.URI;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.todoteg.models.Categoria;
import com.todoteg.services.CategoriaService;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {
    
    @Autowired
    private CategoriaService categoriaService;
    
    @PostMapping("/crear")
    public ResponseEntity<Categoria> crear(@RequestBody Categoria categoria) {
        Categoria nuevaCategoria = categoriaService.crear(categoria);
        
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(nuevaCategoria.getId())
                .toUri();
        
        return ResponseEntity.created(location).body(nuevaCategoria);
    }
    
    @PutMapping("/actualizar/{id}")
    public ResponseEntity<Categoria> actualizar(
            @PathVariable Long id, 
            @RequestBody Categoria categoria) {
        
        categoria.setId(id);
        
        try {
            Categoria categoriaActualizada = categoriaService.actualizar(categoria);
            return ResponseEntity.ok(categoriaActualizada);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        try {
            categoriaService.eliminar(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping
    public ResponseEntity<List<Categoria>> listarTodas() {
        List<Categoria> categorias = categoriaService.listarTodas();
        return ResponseEntity.ok(categorias);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Categoria> obtenerPorId(@PathVariable Long id) {
        return categoriaService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/producto/{productoId}")
    public ResponseEntity<List<Categoria>> obtenerPorProducto(@PathVariable Long productoId) {
        List<Categoria> categorias = categoriaService.obtenerPorProductoId(productoId);
        return ResponseEntity.ok(categorias);
    }
    
    @PostMapping("/crear-varias")
    public ResponseEntity<List<Categoria>> crearVarias(@RequestBody List<Categoria> categorias) {
        List<Categoria> categoriasCreadas = categoriaService.crearVarias(categorias);
        return ResponseEntity.ok(categoriasCreadas);
    }
    
    @GetMapping("/existe/{id}")
    public ResponseEntity<Boolean> existe(@PathVariable Long id) {
        boolean existe = categoriaService.existeCategoria(id);
        return ResponseEntity.ok(existe);
    }
}