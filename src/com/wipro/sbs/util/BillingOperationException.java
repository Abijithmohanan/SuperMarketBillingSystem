package com.wipro.sbs.util;

// This exception is thrown for invalid billing actions like empty bill or wrong quantity
public class BillingOperationException extends Exception {

	// Constructor that accepts an error message
	public BillingOperationException(String message) {
		super(message);
	}

}
