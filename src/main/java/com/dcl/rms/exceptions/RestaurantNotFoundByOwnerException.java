package com.dcl.rms.exceptions;

public class RestaurantNotFoundByOwnerException extends RuntimeException {
	private String message;

	public String getMessage() {
		return message;
	}

	

	public RestaurantNotFoundByOwnerException(String message) {
		super();
		this.message = message;
	}
	

}
