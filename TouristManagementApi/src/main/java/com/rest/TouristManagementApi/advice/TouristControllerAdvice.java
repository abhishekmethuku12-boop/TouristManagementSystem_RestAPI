package com.rest.TouristManagementApi.advice;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.rest.TouristManagementApi.exception.TouristNotFoundException;

@RestControllerAdvice
public class TouristControllerAdvice 
{ 
	          @ExceptionHandler(TouristNotFoundException.class)
             public ResponseEntity<ErrorDetails> handleException(TouristNotFoundException e){
	        	  ErrorDetails error= new ErrorDetails("404 NOT FOUND",e.getMessage(),LocalDateTime.now());
            	     return new ResponseEntity<ErrorDetails>(error,HttpStatus.BAD_REQUEST);
             }
	          
	          @ExceptionHandler(Exception.class)
	             public ResponseEntity<ErrorDetails> handleTourException(Exception e){
	        	  ErrorDetails error= new ErrorDetails("Internal Server Error ",e.getMessage(),LocalDateTime.now());
	            	     return new ResponseEntity<ErrorDetails>(error,HttpStatus.INTERNAL_SERVER_ERROR);
	             }
}
