package com.GlobalExceptionhandler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalException {
	@ExceptionHandler(NameNotFoundException.class)
	
	public ResponseEntity <Object> rest(NameNotFoundException ae) {
		return new ResponseEntity<Object> (ae.getMessage(),HttpStatus.ALREADY_REPORTED);
	}
	
@ExceptionHandler(PriceNotFoundException.class)
public ResponseEntity <Object> r(PriceNotFoundException e) {
		return new ResponseEntity <Object> (e.getMessage(),HttpStatus.ALREADY_REPORTED);
	}
@ExceptionHandler(Colornotfoundexception.class)
public ResponseEntity <Object> c(Colornotfoundexception r) {
	return new ResponseEntity <Object> (r.getMessage(),HttpStatus.ALREADY_REPORTED);
 }



}
