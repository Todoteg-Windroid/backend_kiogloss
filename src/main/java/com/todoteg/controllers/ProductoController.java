package com.todoteg.controllers;

import java.net.URI;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.todoteg.models.Producto;
import com.todoteg.services.ProductoService;

@RestController
@RequestMapping("/productos")
public class ProductoController {
	
	@Autowired
	private ProductoService service;
	
	@GetMapping
	public ResponseEntity<List<Producto>> listar(){
		List<Producto> lista =  service.Listar();
		
		return new ResponseEntity<>(lista, HttpStatus.OK);
	}
	
	@GetMapping("/buscar")
    public ResponseEntity<List<Producto>> findByName(@RequestParam("nombre") String nombre) {
        List<Producto> productos = service.buscarPorNombre(nombre);
        
        return new ResponseEntity<>(productos, HttpStatus.OK);
    }
	
	@GetMapping("/{id}")
	public ResponseEntity<Producto> ListarUno(@PathVariable Long id){
		Producto obj = service.obtenerUno(id);
		
		return new ResponseEntity<>(obj, HttpStatus.OK);
	}
	
	@PatchMapping("/{id}")
	public ResponseEntity<Producto> actualizar(@PathVariable Long id, @RequestBody Producto producto) {
		Producto obj = service.actualizar(id, producto);
		
		return new ResponseEntity<>(obj, HttpStatus.OK);
	}
	
	@PostMapping("/crear")
	public ResponseEntity<Producto> registrar(@RequestBody Producto producto) {
		
		Producto obj = service.guardar(producto);
		
		URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(obj.getId()).toUri();
		return ResponseEntity.created(location).body(obj);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> borrar(@PathVariable("id") Long id) {
		service.eliminar(id);
		
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}
	
    @PostMapping("/{productoId}/categorias/{categoriaId}")
    public ResponseEntity<Void> agregarCategoria(
            @PathVariable Long productoId, 
            @PathVariable Long categoriaId) {
        
        service.agregarCategoria(productoId, categoriaId);
        return ResponseEntity.ok().build();
    }
    
    @DeleteMapping("/{productoId}/categorias/{categoriaId}")
    public ResponseEntity<Void> eliminarCategoria(
            @PathVariable Long productoId, 
            @PathVariable Long categoriaId) {
        
        service.eliminarCategoria(productoId, categoriaId);
        return ResponseEntity.noContent().build();
    }
	
}
