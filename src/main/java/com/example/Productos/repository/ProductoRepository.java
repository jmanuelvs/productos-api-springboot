package com.example.Productos.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Productos.model.Producto;

public interface ProductoRepository extends JpaRepository<Producto,Long>{

	List<Producto> findByNombreContainingIgnoreCase(String nombre);
	List<Producto> findByPrecioBetween(Double min, Double max);
	List<Producto> findByCantidadGreaterThan(Integer cantidad);
}
