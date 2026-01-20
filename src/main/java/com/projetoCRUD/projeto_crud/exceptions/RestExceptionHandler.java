package com.projetoCRUD.projeto_crud.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;


@ControllerAdvice
public class RestExceptionHandler extends ResponseEntityExceptionHandler {
	
	@ExceptionHandler(IDnotFound.class)
   public ResponseEntity<String> IDNotFound(IDnotFound exception) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exception.getMessage());
}
	
	@ExceptionHandler(NoSuchElementException.class)
	   public ResponseEntity<String> deleteError(NoSuchElementException exception) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exception.getMessage());
	}
	
}