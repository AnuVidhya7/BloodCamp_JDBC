package com.bloodcamp.util;

public class ValidationException extends Exception {
	private String message;
	public ValidationException(String message) {
		super(message);
		this.message=message;
	}
	public String toString() {
		return "Validation Error: "+message;
	}
}
