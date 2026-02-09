package com.example.Productos.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductoResponseDTO {

	private Long id;
	private String nombre;
	private String descripcion;
	private Double precio;
	private Integer cantidad;
	private LocalDateTime fechaCreacion;
}
