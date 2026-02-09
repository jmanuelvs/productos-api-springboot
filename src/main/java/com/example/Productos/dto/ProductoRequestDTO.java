package com.example.Productos.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductoRequestDTO {

	@NotBlank(message = "El nombre es obligatorio")
	@Size(min = 3, max = 50, message = "El nombre debe tener entre 3 y 50 caracteres")
	private String nombre;
	
	@NotBlank(message = "La descripcion obligatorio")
	@Size(min = 5, max = 200, message = "El nombre debe tener entre 5 y 200 caracteres")
	private String descripcion;
	
	@NotNull(message = "El precio es obligatorio")
	@Positive(message = "El precio debe ser mayor a 0")
	private Double precio;
	
	@NotNull(message = "La cantidad es obligatorio")
	@PositiveOrZero(message = "La cantidad no puede ser negativa")
	private Integer cantidad;
}
