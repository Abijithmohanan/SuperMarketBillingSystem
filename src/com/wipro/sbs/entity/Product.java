package com.wipro.sbs.entity;

// This class represents a product available in the supermarket
public class Product {

	// Private fields - can only be accessed using getters and setters
	private String productId;
	private String productName;
	private double price;
	private int stock;

	// Constructor to create a Product object with all details
	public Product(String productId, String productName, double price, int stock) {
		this.productId = productId;
		this.productName = productName;
		this.price = price;
		this.stock = stock;
	}

	// Getter for productId
	public String getProductId() {
		return productId;
	}

	// Setter for productId
	public void setProductId(String productId) {
		this.productId = productId;
	}

	// Getter for productName
	public String getProductName() {
		return productName;
	}

	// Setter for productName
	public void setProductName(String productName) {
		this.productName = productName;
	}

	// Getter for price
	public double getPrice() {
		return price;
	}

	// Setter for price
	public void setPrice(double price) {
		this.price = price;
	}

	// Getter for stock
	public int getStock() {
		return stock;
	}

	// Setter for stock
	public void setStock(int stock) {
		this.stock = stock;
	}

}
