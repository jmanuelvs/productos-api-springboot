package com.example.Productos.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Productos.model.Producto;

public interface ProductoRepository extends JpaRepository<Producto,Long>{

}
