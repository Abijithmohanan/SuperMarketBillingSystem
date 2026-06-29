package com.wipro.sbs.util;

// This exception is thrown when the requested quantity exceeds available stock
public class OutOfStockException extends Exception {

	// Constructor that accepts an error message
	public OutOfStockException(String message) {
		super(message);
	}

}
