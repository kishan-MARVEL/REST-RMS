package com.dcl.rms.exceptions;

public class RestaurantNotFoundByLocationException extends RuntimeException {
	
	private String message;

	public String getMessage() {
		return message;
	}

	public RestaurantNotFoundByLocationException(String message) {
		super();
		this.message = message;
	}

	
	

}
