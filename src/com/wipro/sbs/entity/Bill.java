package com.wipro.sbs.entity;

import java.util.ArrayList;

// This class represents a complete bill for a customer
public class Bill {

	// Private fields
	private String billId;
	private ArrayList<BillItem> items;
	private double totalAmount;

	// Constructor to create a Bill with ID, list of items, and total amount
	public Bill(String billId, ArrayList<BillItem> items, double totalAmount) {
		this.billId = billId;
		this.items = items;
		this.totalAmount = totalAmount;
	}

	// Getter for billId
	public String getBillId() {
		return billId;
	}

	// Setter for billId
	public void setBillId(String billId) {
		this.billId = billId;
	}

	// Getter for items list
	public ArrayList<BillItem> getItems() {
		return items;
	}

	// Setter for items list
	public void setItems(ArrayList<BillItem> items) {
		this.items = items;
	}

	// Getter for totalAmount
	public double getTotalAmount() {
		return totalAmount;
	}

	// Setter for totalAmount
	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}

}
