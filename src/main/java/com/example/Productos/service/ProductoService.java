package com.example.Productos.service;

import java.util.List;

import com.example.Productos.dto.ProductoRequestDTO;
import com.example.Productos.dto.ProductoResponseDTO;

public interface ProductoService {

	ProductoResponseDTO crear(ProductoRequestDTO dto);
	List<ProductoResponseDTO> obtenerTodos();
	ProductoResponseDTO obtenerPorId(Long id);
	ProductoResponseDTO actualizar(Long id, ProductoRequestDTO dto);
	void eliminar(Long id);
}
