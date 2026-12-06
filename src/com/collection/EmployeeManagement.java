package com.collection;

import java.util.Enumeration;
import java.util.Vector;

public class EmployeeManagement {

	public static void main(String[] args) {
		
		EmployeeManagement em = new EmployeeManagement();
		em.addInput();
		em.display();

	}
	
	Vector<Employee1> empl = new Vector<Employee1>();
	void addInput()
	{
		Employee1 emp1 = new Employee1(1, "Prasad", "Hadapsar");
		Employee1 emp2 = new Employee1(2, "Janhavi", "Saswad");
		Employee1 emp3 = new Employee1(3, "Vedant", "Kolhapur");
		
		empl.add(emp1);
		empl.add(emp2);
		empl.add(emp3);
	}
	
	void display()
	{
		Enumeration<Employee1> e = empl.elements();
		
		while(e.hasMoreElements())
		{
			Employee1 empl = e.nextElement();
			
			System.out.println("Employee no is: "+empl.EmployeeNo);
			System.out.println("Employee name is: "+empl.EmployeeName);
			System.out.println("Employee Address is: "+empl.Address);
			
			System.out.println("----------------------");
		}
		
		
		
	}

}
