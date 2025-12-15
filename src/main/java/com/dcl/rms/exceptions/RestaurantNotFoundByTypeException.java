package com.dcl.rms.exceptions;

public class RestaurantNotFoundByTypeException extends RuntimeException {
	
	private String message;

	public String getMessage() {
		return message;
	}

	public RestaurantNotFoundByTypeException(String message) {
		super();
		this.message = message;
	}

	
	
	

}
