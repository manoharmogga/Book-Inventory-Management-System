package com.cg.bookinventorymanagement.Exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.orm.jpa.JpaObjectRetrievalFailureException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import jakarta.servlet.http.HttpServletRequest;

@ControllerAdvice
public class CustomExceptionHandler {
		
	@ExceptionHandler(HttpMessageNotReadableException.class)
	public ResponseEntity<CustomErrorResponse> handleHttpParserException(HttpMessageNotReadableException ex,
			HttpServletRequest request) {
		CustomErrorResponse cer = new CustomErrorResponse();
		cer.setStatus(HttpStatus.BAD_REQUEST.value());
		cer.setMsg(ex.getMessage());
		cer.setTimestamp(System.currentTimeMillis());
		return new ResponseEntity<CustomErrorResponse>(cer, HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(JpaObjectRetrievalFailureException.class)
	public ResponseEntity<CustomErrorResponse> handleJpaException(JpaObjectRetrievalFailureException ex,
			HttpServletRequest request) {
		CustomErrorResponse cer = new CustomErrorResponse();
		cer.setStatus(HttpStatus.BAD_REQUEST.value());
		cer.setMsg(ex.getMessage());
		cer.setTimestamp(System.currentTimeMillis());
		return new ResponseEntity<CustomErrorResponse>(cer, HttpStatus.BAD_REQUEST);
	}

	@ExceptionHandler(NotFoundException.class)
	public ResponseEntity<CustomErrorResponse> handleNotFound(NotFoundException ex) {
		CustomErrorResponse cer = new CustomErrorResponse();
		cer.setStatus(HttpStatus.NOT_FOUND.value());
		cer.setMsg(ex.getMessage());
		cer.setTimestamp(System.currentTimeMillis());
		return new ResponseEntity<CustomErrorResponse>(cer, HttpStatus.NOT_FOUND);
	}

	@ExceptionHandler(InvalidDataException.class)
	public ResponseEntity<CustomErrorResponse> handleInvalidData(InvalidDataException ex) {
		CustomErrorResponse cer = new CustomErrorResponse();
		cer.setStatus(HttpStatus.BAD_REQUEST.value());
		cer.setMsg(ex.getMessage());
		cer.setTimestamp(System.currentTimeMillis());
		return new ResponseEntity<CustomErrorResponse>(cer, HttpStatus.BAD_REQUEST);
	}
	
}
