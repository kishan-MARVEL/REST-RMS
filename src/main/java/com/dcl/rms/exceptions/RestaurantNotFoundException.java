package com.dcl.rms.exceptions;

public class RestaurantNotFoundException extends RuntimeException {
	
	private String message;
	

	public String getMessage() {
		return message;
	}


	public RestaurantNotFoundException(String message) {
		super();
		this.message = message;
	}
	
	

}
