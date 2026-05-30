package com.universidad.productosservice.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ProductoExceptionHandler {

	@ExceptionHandler(RuntimeException.class)
	public ResponseEntity<Void> manejarNoEncontrado() {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
	}

	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<Void> manejarSolicitudInvalida() {
		return ResponseEntity.badRequest().build();
	}
}
