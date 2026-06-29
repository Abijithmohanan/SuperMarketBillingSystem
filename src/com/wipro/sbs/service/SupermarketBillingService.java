package com.wipro.sbs.service;

import java.util.ArrayList;

import com.wipro.sbs.entity.Bill;
import com.wipro.sbs.entity.BillItem;
import com.wipro.sbs.entity.Product;
import com.wipro.sbs.util.BillNotFoundException;
import com.wipro.sbs.util.BillingOperationException;
import com.wipro.sbs.util.OutOfStockException;
import com.wipro.sbs.util.ProductNotFoundException;

// This is the main service class that handles all billing operations
public class SupermarketBillingService {

	// List of products available in the supermarket
	private ArrayList<Product> products;

	// List of all bills generated so far
	private ArrayList<Bill> bills;

	// Constructor - initializes the service with existing products and bills
	// This simulates a real POS terminal where data is already loaded
	public SupermarketBillingService(ArrayList<Product> products, ArrayList<Bill> bills) {
		this.products = products;
		this.bills = bills;
	}

	// This method searches for a product using its ID
	// If product is not found, it throws ProductNotFoundException
	public Product findProduct(String productId) throws ProductNotFoundException {

		// Loop through all products and check if the ID matches
		for (int i = 0; i < products.size(); i++) {
			Product p = products.get(i);
			if (p.getProductId().equals(productId)) {
				return p; // Product found, return it
			}
		}

		// If we reach here, product was not found
		throw new ProductNotFoundException("Product not found with ID: " + productId);
	}

	// This method checks if enough stock is available for a product
	// If stock is not enough, it throws OutOfStockException
	public void checkStock(String productId, int quantity) throws OutOfStockException, ProductNotFoundException {

		// First find the product
		Product p = findProduct(productId);

		// Check if available stock is less than requested quantity
		if (p.getStock() < quantity) {
			throw new OutOfStockException("Not enough stock for: " + p.getProductName()
					+ " | Available: " + p.getStock() + " | Requested: " + quantity);
		}
	}

	// This method generates a complete bill for the customer
	// It validates products, checks stock, deducts stock, calculates total, and saves the bill
	public Bill generateBill(ArrayList<BillItem> items)
			throws ProductNotFoundException, OutOfStockException, BillingOperationException {

		// Check if the items list is empty
		if (items == null || items.size() == 0) {
			throw new BillingOperationException("Bill items list cannot be empty.");
		}

		// Validate each item - check product exists and quantity is valid
		for (int i = 0; i < items.size(); i++) {
			BillItem item = items.get(i);

			// Quantity must be at least 1
			if (item.getQuantity() <= 0) {
				throw new BillingOperationException("Invalid quantity for product ID: " + item.getProductId());
			}

			// Check if product exists (throws ProductNotFoundException if not found)
			findProduct(item.getProductId());

			// Check if stock is available (throws OutOfStockException if not enough)
			checkStock(item.getProductId(), item.getQuantity());
		}

		// All validations passed - now deduct stock for each item
		for (int i = 0; i < items.size(); i++) {
			BillItem item = items.get(i);
			Product p = findProduct(item.getProductId());
			p.setStock(p.getStock() - item.getQuantity()); // Reduce stock
		}

		// Calculate total amount
		double total = calculateTotal(items);

		// Generate a unique bill ID using current time
		String billId = "BILL" + System.currentTimeMillis();

		// Create the Bill object
		Bill bill = new Bill(billId, items, total);

		// Add the bill to bills list
		bills.add(bill);

		return bill;
	}

	// This private method calculates the total amount of the bill
	// It multiplies quantity x price for each item and adds them all up
	private double calculateTotal(ArrayList<BillItem> items) throws ProductNotFoundException {

		double total = 0.0;

		for (int i = 0; i < items.size(); i++) {
			BillItem item = items.get(i);
			Product p = findProduct(item.getProductId());

			// Add this item's cost: price * quantity
			total = total + (p.getPrice() * item.getQuantity());
		}

		return total;
	}

	// This method cancels a bill
	// It restores the stock for all items in the bill and removes the bill from history
	public void cancelBill(String billId) throws BillNotFoundException {

		Bill billToCancel = null;

		// Search for the bill with matching ID
		for (int i = 0; i < bills.size(); i++) {
			Bill b = bills.get(i);
			if (b.getBillId().equals(billId)) {
				billToCancel = b;
				break;
			}
		}

		// If bill not found, throw exception
		if (billToCancel == null) {
			throw new BillNotFoundException("Bill not found with ID: " + billId);
		}

		// Restore stock for each item in the cancelled bill
		ArrayList<BillItem> cancelledItems = billToCancel.getItems();
		for (int i = 0; i < cancelledItems.size(); i++) {
			BillItem item = cancelledItems.get(i);

			// Find the product and add the quantity back to stock
			for (int j = 0; j < products.size(); j++) {
				Product p = products.get(j);
				if (p.getProductId().equals(item.getProductId())) {
					p.setStock(p.getStock() + item.getQuantity()); // Restore stock
					break;
				}
			}
		}

		// Remove the bill from the bills list
		bills.remove(billToCancel);
	}

	// This method prints the full details of a bill (itemized receipt)
	public void printBillDetails(String billId) throws BillNotFoundException {

		Bill targetBill = null;

		// Search for the bill
		for (int i = 0; i < bills.size(); i++) {
			Bill b = bills.get(i);
			if (b.getBillId().equals(billId)) {
				targetBill = b;
				break;
			}
		}

		// If bill not found, throw exception
		if (targetBill == null) {
			throw new BillNotFoundException("Bill not found with ID: " + billId);
		}

		// Print bill header
		System.out.println("========================================");
		System.out.println("         SUPERMARKET BILL RECEIPT       ");
		System.out.println("========================================");
		System.out.println("Bill ID : " + targetBill.getBillId());
		System.out.println("----------------------------------------");
		System.out.printf("%-20s %5s %8s %10s%n", "Product Name", "Qty", "Price", "Subtotal");
		System.out.println("----------------------------------------");

		// Print each item
		ArrayList<BillItem> itemList = targetBill.getItems();
		for (int i = 0; i < itemList.size(); i++) {
			BillItem item = itemList.get(i);

			// Try to find the product to get its name and price
			try {
				Product p = findProduct(item.getProductId());
				double subtotal = p.getPrice() * item.getQuantity();
				System.out.printf("%-20s %5d %8.2f %10.2f%n",
						p.getProductName(), item.getQuantity(), p.getPrice(), subtotal);
			} catch (ProductNotFoundException e) {
				System.out.println("Product not found: " + item.getProductId());
			}
		}

		// Print total
		System.out.println("----------------------------------------");
		System.out.printf("%-35s %10.2f%n", "TOTAL AMOUNT (Rs.):", targetBill.getTotalAmount());
		System.out.println("========================================");
	}

	// This method displays a summary of all bills
	public void displayAllBills() {

		// Check if there are any bills
		if (bills.size() == 0) {
			System.out.println("No bills found.");
			return;
		}

		System.out.println("========================================");
		System.out.println("           ALL BILLS SUMMARY            ");
		System.out.println("========================================");
		System.out.printf("%-25s %20s%n", "Bill ID", "Total Amount (Rs.)");
		System.out.println("----------------------------------------");

		// Print each bill
		for (int i = 0; i < bills.size(); i++) {
			Bill b = bills.get(i);
			System.out.printf("%-25s %20.2f%n", b.getBillId(), b.getTotalAmount());
		}

		System.out.println("========================================");
		System.out.println("Total Bills: " + bills.size());
	}

}
