package com.example.Productos.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Productos.dto.ProductoRequestDTO;
import com.example.Productos.dto.ProductoResponseDTO;
import com.example.Productos.service.ProductoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

	@Autowired
	private ProductoService productoService;
	
	//Crear producto
	@PostMapping
	public ResponseEntity<ProductoResponseDTO> crear(@Valid @RequestBody ProductoRequestDTO dto){
		ProductoResponseDTO nuevo = productoService.crear(dto);
		return new ResponseEntity<>(nuevo, HttpStatus.CREATED);
	}
	
	//Obtener Todos
	@GetMapping
	public ResponseEntity<List<ProductoResponseDTO>> obtenerTodos(){
		return ResponseEntity.ok(productoService.obtenerTodos());
	}
	
	//Obtener por id
	@GetMapping("/{id}")
	public ResponseEntity<ProductoResponseDTO> obtenerPorId(@PathVariable Long id){
		return ResponseEntity.ok(productoService.obtenerPorId(id));
	}
	
	//Actualizar
	@PutMapping("/{id}")
	public ResponseEntity<ProductoResponseDTO> actualizar(@PathVariable Long id,@Valid @RequestBody ProductoRequestDTO dto){
		return ResponseEntity.ok(productoService.actualizar(id, dto));
	}
	
	//Eliminar
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminar(@PathVariable Long id){
       
		productoService.eliminar(id);
        return ResponseEntity.noContent().build();
    
	}
}
