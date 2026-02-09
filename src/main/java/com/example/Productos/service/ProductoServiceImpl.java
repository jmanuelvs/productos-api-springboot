package com.example.Productos.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Productos.dto.ProductoRequestDTO;
import com.example.Productos.dto.ProductoResponseDTO;
import com.example.Productos.model.Producto;
import com.example.Productos.repository.ProductoRepository;

@Service
public class ProductoServiceImpl implements ProductoService {

	@Autowired
	private ProductoRepository productoRepository;
	
	
	@Override
	public ProductoResponseDTO crear(ProductoRequestDTO dto) {
		
		Producto producto = new Producto(); 
		producto.setNombre(dto.getNombre());
		producto.setDescripcion(dto.getDescripcion());
		producto.setPrecio(dto.getPrecio());
		producto.setCantidad(dto.getCantidad());
		producto.setFechaCreacion(LocalDateTime.now());
		
		Producto guardado = productoRepository.save(producto);
		
		return convertirAResponseDTO(guardado);
	}

	

	@Override
	public List<ProductoResponseDTO> obtenerTodos() {
		return productoRepository.findAll()
				.stream()
				.map(this::convertirAResponseDTO)
				.toList();
	}

	@Override
	public ProductoResponseDTO obtenerPorId(Long id) {
		Producto producto = productoRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Producto no encontrado con id: " + id));
		return convertirAResponseDTO(producto);
	}

	@Override
	public ProductoResponseDTO actualizar(Long id, ProductoRequestDTO dto) {
		
		Producto producto = productoRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("No se puede actualizar. Producto no encontrado con id: " + id));
		
		producto.setNombre(dto.getNombre());
		producto.setDescripcion(dto.getDescripcion());
		producto.setCantidad(dto.getCantidad());
		producto.setPrecio(dto.getPrecio());
		
		Producto actualizado = productoRepository.save(producto);
		
		return convertirAResponseDTO(actualizado);
	}

	@Override
	public void eliminar(Long id) {
		Producto producto = productoRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("No se puede Eliminar. Producto no encontrado con id: " + id));
		
		productoRepository.delete(producto);
	}
	
	private ProductoResponseDTO convertirAResponseDTO(Producto producto) {
		return ProductoResponseDTO.builder()
				.id(producto.getId())
				.nombre(producto.getNombre())
				.descripcion(producto.getDescripcion())
				.precio(producto.getPrecio())
				.cantidad(producto.getCantidad())
				.fechaCreacion(producto.getFechaCreacion())
				.build();
	}
}
