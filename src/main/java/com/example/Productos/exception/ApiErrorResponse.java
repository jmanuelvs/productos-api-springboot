package com.example.Productos.exception;

import java.time.LocalDateTime;
import java.util.Map;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ApiErrorResponse {

	private LocalDateTime timestamp;
	private int status;
	private String error;
	private String path;
	
	//errores de validacion(campo -> mensaje)
	private Map<String, String> validationErrors;
	
}
