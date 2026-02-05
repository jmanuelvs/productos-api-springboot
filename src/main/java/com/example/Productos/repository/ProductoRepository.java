package com.example.Productos.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Productos.model.Producto;

public interface ProductoRepository extends JpaRepository<Producto,Long>{

	List<Producto> findbyNombreContaingIgnoreCase(String nombre);
	List<Producto> findbyPrecioBetween(Double min, Double max);
	List<Producto> findbyCantidadGreaterThan(Integer cantidad);
}
