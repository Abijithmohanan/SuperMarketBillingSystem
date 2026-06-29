package com.wipro.sbs.util;

// This exception is thrown when a product ID does not exist in the inventory
public class ProductNotFoundException extends Exception {

	// Constructor that accepts an error message
	public ProductNotFoundException(String message) {
		super(message);
	}

}
