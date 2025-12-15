package com.dcl.rms.exceptions;

public class RestaurantNotFoundByTitleException extends RuntimeException {
	
	private String message;

	public String getMessage() {
		return message;
	}

	public RestaurantNotFoundByTitleException(String message) {
		super();
		this.message = message;
	}

	
	

}
