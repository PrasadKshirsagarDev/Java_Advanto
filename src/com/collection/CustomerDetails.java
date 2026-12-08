package com.collection;

import java.util.HashSet;
import java.util.Set;

public class CustomerDetails {

	public static void main(String[] args) {
		Customer cust1 = new Customer(1, "Prasad", "Pune");
		Customer cust2 = new Customer(1, "Abhinav", "Kokan");
		Customer cust3 = new Customer(2, "Vedant", "Kolhapur");
		Customer cust4 = new Customer(4, "Sahil", "Nagpur");
		
		Set<Customer> container = new HashSet<Customer>();
		
		container.add(cust1);
		container.add(cust2);
		container.add(cust3);
		container.add(cust4);
		
		System.out.println("Customer List: "+container);
	}

}
