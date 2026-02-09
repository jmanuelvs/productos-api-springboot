package com.example.Productos.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {

	//Validaciones 400
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ApiErrorResponse> handleValidationErrors(
			MethodArgumentNotValidException ex,
			HttpServletRequest request){
		
	Map<String, String> errores = new HashMap<>();
	
	ex.getBindingResult().getFieldErrors().forEach(error -> {
        errores.put(error.getField(), error.getDefaultMessage());
    });
		
	ApiErrorResponse response = ApiErrorResponse.builder()
			.timestamp(LocalDateTime.now())
			.status(HttpStatus.BAD_REQUEST.value())
			.error("Error de validacion")
			.path(request.getRequestURI())
			.validationErrors(errores)
			.build();
	
	return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
	
	}
	
	
	// Producto no encontrado 404
	@ExceptionHandler(RuntimeException.class)
	public ResponseEntity<ApiErrorResponse> handlerRuntimeException(
			RuntimeException ex,
			HttpServletRequest request){
		
		ApiErrorResponse response = ApiErrorResponse.builder()
				.timestamp(LocalDateTime.now())
				.status(HttpStatus.NOT_FOUND.value())
				.error(ex.getMessage())
				.path(request.getRequestURI())
				.build();
		
		return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
	}
	
}
