package com.bloodcamp.util;

public class MedicalDeferralException extends Exception{
	public MedicalDeferralException(String message) {
        super(message);
    }

    @Override
    public String toString() {
        return getMessage();
    }
}
