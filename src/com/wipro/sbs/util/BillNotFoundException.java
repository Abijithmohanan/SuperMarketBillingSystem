package com.wipro.sbs.util;

// This exception is thrown when a bill ID is not found in billing history
public class BillNotFoundException extends Exception {

	// Constructor that accepts an error message
	public BillNotFoundException(String message) {
		super(message);
	}

}
