package com.inputOutput;

import java.io.Serializable;

public class Employee1 implements Serializable{
	
	private int securecode;
	private String empName;
	private String empDesg;
	private long salary;
	public Employee1(int securecode, String empName, String empDesg, long salary) {
		super();
		this.securecode = securecode;
		this.empName = empName;
		this.empDesg = empDesg;
		this.salary = salary;
	}
	@Override
	public String toString() {
		return "Employee1 [securecode=" + securecode + ", empName=" + empName + ", empDesg=" + empDesg + ", salary="
				+ salary + "]";
	}
	 
	
}
