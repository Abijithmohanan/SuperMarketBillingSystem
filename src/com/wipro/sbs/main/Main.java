package com.wipro.sbs.main;

import java.util.ArrayList;

import com.wipro.sbs.entity.*;
import com.wipro.sbs.service.SupermarketBillingService;
import com.wipro.sbs.util.*;

public class Main {

	public static void main(String[] args) {

		// Step 1: Create product list and add products to inventory
		ArrayList<Product> products = new ArrayList<>();
		products.add(new Product("P001", "Bread", 45.0, 40));
		products.add(new Product("P002", "Milk", 35.0, 50));
		products.add(new Product("P003", "Eggs (Pack of 6)", 60.0, 30));

		// Step 2: Create empty bills list
		ArrayList<Bill> bills = new ArrayList<>();

		// Step 3: Create the billing service with products and bills
		SupermarketBillingService service = new SupermarketBillingService(products, bills);

		try {

			// Step 4: Create a list of items to bill
			ArrayList<BillItem> items = new ArrayList<>();
			items.add(new BillItem("P001", 2)); // 2 Breads
			items.add(new BillItem("P003", 1)); // 1 Pack of Eggs

			// Step 5: Generate the bill
			Bill bill = service.generateBill(items);
			System.out.println("Bill Generated: " + bill.getBillId());

			// Step 6: Print full bill details
			service.printBillDetails(bill.getBillId());

			// Step 7: Cancel the bill
			System.out.println("\n--- Cancelling Bill ---");
			service.cancelBill(bill.getBillId());
			System.out.println("Bill cancelled successfully!");

			// Step 8: Display all bills (should be empty now since we cancelled)
			System.out.println("\n--- All Bills ---");
			service.displayAllBills();

		} catch (ProductNotFoundException | OutOfStockException |
				BillNotFoundException | BillingOperationException ex) {
			System.out.println(ex);
		} catch (Exception ex) {
			System.out.println("Unexpected Error: " + ex);
		}

	}

}
