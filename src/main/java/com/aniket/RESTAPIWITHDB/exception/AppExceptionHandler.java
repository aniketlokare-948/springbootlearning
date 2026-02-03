package com.aniket.RESTAPIWITHDB.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class AppExceptionHandler {
	
	@ExceptionHandler
	public ResponseEntity<ErrorResponse> handle(Exception e) {
		
		ErrorResponse errorResponse= new ErrorResponse();
		
		errorResponse.setMsg(e.getMessage());
		errorResponse.setDateTime(LocalDateTime.now());
		
		return new ResponseEntity<ErrorResponse>(errorResponse,HttpStatus.INTERNAL_SERVER_ERROR);
		
	}

}
