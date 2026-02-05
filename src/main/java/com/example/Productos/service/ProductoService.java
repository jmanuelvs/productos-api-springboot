package com.example.Productos.service;

import java.util.List;

import com.example.Productos.model.Producto;

public interface ProductoService {

	Producto crear(Producto producto);
	List<Producto> obtenerTodos();
	Producto obtenerPorId(Long id);
	Producto actualizar(Long id, Producto producto);
	void eliminar(Long id);
}
