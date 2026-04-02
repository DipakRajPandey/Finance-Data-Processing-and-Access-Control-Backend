package com.finance.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalException {
 @ExceptionHandler(ResourceNotFoundException.class)
 public ResponseEntity<ErrorResponse> handleResourceNotFoundException(ResourceNotFoundException ex)
 {
	 ErrorResponse error=new ErrorResponse(HttpStatus.NOT_FOUND.value(),ex.getLocalizedMessage());
	 return new ResponseEntity<>(error,HttpStatus.NOT_FOUND);
 }
 
 @ExceptionHandler(AccessDeniedException.class)
 public ResponseEntity<ErrorResponse> handleAccessDeniedException(AccessDeniedException ex){
	 ErrorResponse error=new ErrorResponse(HttpStatus.NOT_ACCEPTABLE .value(),ex.getLocalizedMessage());
	 return new ResponseEntity<>(error,HttpStatus.NOT_ACCEPTABLE);
 }
 
 @ExceptionHandler(DuplicateResourceException.class)
 public ResponseEntity<ErrorResponse> handleDuplicateResourceException(DuplicateResourceException ex){
	 ErrorResponse error=new ErrorResponse(HttpStatus.NOT_ACCEPTABLE .value(),ex.getLocalizedMessage());
	 return new ResponseEntity<>(error,HttpStatus.NOT_ACCEPTABLE);
 }
 
 
 
 
}
