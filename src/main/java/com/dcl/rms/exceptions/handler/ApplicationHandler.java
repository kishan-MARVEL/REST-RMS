package com.dcl.rms.exceptions.handler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

import com.dcl.rms.exceptions.RestaurantNotFoundByIdException;
import com.dcl.rms.exceptions.RestaurantNotFoundByLocationException;
import com.dcl.rms.exceptions.RestaurantNotFoundByOwnerException;
import com.dcl.rms.exceptions.RestaurantNotFoundByTitleException;
import com.dcl.rms.exceptions.RestaurantNotFoundByTypeException;
import com.dcl.rms.exceptions.RestaurantNotFoundException;
import com.dcl.rms.util.ErrorStructure;

@ControllerAdvice
@ResponseBody
public class ApplicationHandler {
	
	@ExceptionHandler
	public ResponseEntity<ErrorStructure> handleRestaurantNotFoundById(RestaurantNotFoundByIdException ex) {
		
		ErrorStructure er = new ErrorStructure();
		er.setErrorCode(HttpStatus.NOT_FOUND.value());
		er.setMessage(ex.getMessage());
		er.setError("Restaurent with reqested id is not available in the database");
		
		return new ResponseEntity<ErrorStructure>(er, HttpStatus.NOT_FOUND);
		
	}
	
	@ExceptionHandler
	public ResponseEntity<ErrorStructure> handleRestaurentNotFound(RestaurantNotFoundException ex){
		
		ErrorStructure er = new ErrorStructure();
		er.setErrorCode(HttpStatus.NOT_FOUND.value());
		er.setMessage(ex.getMessage());
		er.setError("No Restaurents records available in the database");
		
		return new ResponseEntity<ErrorStructure>(er, HttpStatus.NOT_FOUND); 
	}
	
	@ExceptionHandler
	public ResponseEntity<ErrorStructure> handleRestaurentNotFoundByType(RestaurantNotFoundByTypeException ex){
		
		ErrorStructure er = new ErrorStructure();
		er.setErrorCode(HttpStatus.NOT_FOUND.value());
		er.setMessage(ex.getMessage());
		er.setError("Restaurent with reqested type is not available in the database");
		
		return new ResponseEntity<ErrorStructure>(er, HttpStatus.NOT_FOUND); 
	}
	
	@ExceptionHandler
	public ResponseEntity<ErrorStructure> handleRestaurentNotFoundByLocation(RestaurantNotFoundByLocationException ex){
		
		ErrorStructure er = new ErrorStructure();
		er.setErrorCode(HttpStatus.NOT_FOUND.value());
		er.setMessage(ex.getMessage());
		er.setError("Restaurent with reqested location is not available in the database");
		
		return new ResponseEntity<ErrorStructure>(er, HttpStatus.NOT_FOUND); 
	}
	@ExceptionHandler
	public ResponseEntity<ErrorStructure> handleRestaurentNotFoundByOwner(RestaurantNotFoundByOwnerException ex){
		
		ErrorStructure er = new ErrorStructure();
		er.setErrorCode(HttpStatus.NOT_FOUND.value());
		er.setMessage(ex.getMessage());
		er.setError("Restaurent with reqested owner is not available in the database");
		
		return new ResponseEntity<ErrorStructure>(er, HttpStatus.NOT_FOUND); 
	}
	@ExceptionHandler
	public ResponseEntity<ErrorStructure> handleRestaurentNotFoundByTitle(RestaurantNotFoundByTitleException ex){
		
		ErrorStructure er = new ErrorStructure();
		er.setErrorCode(HttpStatus.NOT_FOUND.value());
		er.setMessage(ex.getMessage());
		er.setError("Restaurent with reqested title is not available in the database");
		
		return new ResponseEntity<ErrorStructure>(er, HttpStatus.NOT_FOUND); 
	}

}
