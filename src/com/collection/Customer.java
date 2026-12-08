package com.collection;

public class Customer {

	int custId;
	String custName;
	String custCity;
	public Customer(int custId, String custName, String custCity) {
		super();
		this.custId = custId;
		this.custName = custName;
		this.custCity = custCity;
	}
	@Override
	public String toString() {
		return "Customer [custId=" + custId + ", custName=" + custName + ", custCity=" + custCity + "]";
	}
	
	@Override
	public int hashCode() {
		// TODO Auto-generated method stub
		return custId;
	}
	
	@Override
	public boolean equals(Object obj) {
		Customer cust = (Customer) obj;
		if(this.custName.equals(cust.custName) && this.custCity.equals(cust.custCity))
		{
			return true;
		}
		return false;
	}
}
