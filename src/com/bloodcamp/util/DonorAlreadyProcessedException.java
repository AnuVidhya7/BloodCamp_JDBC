package com.bloodcamp.util;

public class DonorAlreadyProcessedException extends Exception{
	public DonorAlreadyProcessedException(String message) {
        super(message);
    }

    @Override
    public String toString() {
        return getMessage();
    }
}
