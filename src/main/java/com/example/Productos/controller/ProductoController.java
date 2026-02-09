package com.example.Productos.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Productos.model.Producto;
import com.example.Productos.service.ProductoService;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

	@Autowired
	private ProductoService productoService;
	
	//Crear producto
	@PostMapping
	public ResponseEntity<Producto> crear(@RequestBody Producto producto){
		Producto nuevo = productoService.crear(producto);
		return new ResponseEntity<>(nuevo, HttpStatus.CREATED);
	}
	
	//Obtener Todos
	@GetMapping
	public ResponseEntity<List<Producto>> obtenerTodos(){
		return ResponseEntity.ok(productoService.obtenerTodos());
	}
	
	//Obtener por id
	@GetMapping("/{id}")
	public ResponseEntity<?> obtenerPorId(@PathVariable Long id){
		try {
			Producto producto = productoService.obtenerPorId(id);
			return ResponseEntity.ok(producto);
		} catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
		}
	}
	
	//Actualizar
	public ResponseEntity<?> actualizar(@PathVariable Long id, @RequestBody Producto producto){
		try {
			Producto actuallizado = productoService.actualizar(id, producto);
			return ResponseEntity.ok(actuallizado);
		} catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
		}
	}
	
	//Eliminar
	@DeleteMapping("/{id}")
	public ResponseEntity<String> eliminar(@PathVariable Long id){
        try {
    		productoService.eliminar(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());
        }  
	}
}
