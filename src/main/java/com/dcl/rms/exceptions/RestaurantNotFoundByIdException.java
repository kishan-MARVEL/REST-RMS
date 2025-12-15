package com.dcl.rms.exceptions;

public class RestaurantNotFoundByIdException extends RuntimeException {
	private String message;

	public String getMessage() {
		return message;
	}

	public RestaurantNotFoundByIdException(String message) {
		super();
		this.message = message;
	}

}
