package com.example.Productos.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Productos.model.Producto;
import com.example.Productos.repository.ProductoRepository;

@Service
public class ProductoServiceImpl implements ProductoService {

	@Autowired
	private ProductoRepository productoRepository;
	
	
	@Override
	public Producto crear(Producto producto) {
		producto.setId(null); //Asegura crear uno nuevo
		producto.setFechaCreacion(LocalDateTime.now());
		return productoRepository.save(producto);
	}

	@Override
	public List<Producto> obtenerTodos() {
		return productoRepository.findAll();
	}

	@Override
	public Producto obtenerPorId(Long id) {
		return productoRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Producto no encontrado con id: " + id));
	}

	@Override
	public Producto actualizar(Long id, Producto producto) {
		
		Producto productoExistente = productoRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("No se puede actualizar. Producto no encontrado con id: " + id));
		
		productoExistente.setNombre(producto.getNombre());
		productoExistente.setDescripcion(producto.getDescripcion());
		productoExistente.setCantidad(producto.getCantidad());
		productoExistente.setPrecio(producto.getPrecio());
		
		return productoRepository.save(productoExistente);
	}

	@Override
	public void eliminar(Long id) {
		Producto productoExistente = productoRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("No se puede Eliminar. Producto no encontrado con id: " + id));
		
		productoRepository.delete(productoExistente);
	}

}
