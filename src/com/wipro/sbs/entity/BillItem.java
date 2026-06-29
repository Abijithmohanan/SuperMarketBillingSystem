package com.wipro.sbs.entity;

// This class represents a single item (line item) in a customer's bill
public class BillItem {

	// Private fields
	private String productId;
	private int quantity;

	// Constructor to create a BillItem with product ID and quantity
	public BillItem(String productId, int quantity) {
		this.productId = productId;
		this.quantity = quantity;
	}

	// Getter for productId
	public String getProductId() {
		return productId;
	}

	// Setter for productId
	public void setProductId(String productId) {
		this.productId = productId;
	}

	// Getter for quantity
	public int getQuantity() {
		return quantity;
	}

	// Setter for quantity
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

}
