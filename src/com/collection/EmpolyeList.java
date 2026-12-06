package com.collection;

import java.util.ArrayList;
import java.util.Iterator;

public class EmpolyeList {

	public static void main(String[] args) {
		
		ArrayList<Employee> emp = new ArrayList<Employee>();
		
		Employee e1 = new Employee(1, "Prasad", 123456);
		Employee e2 = new Employee(2, "Vedant", 23456);
		Employee e3 = new Employee(3, "Sangram", 3456);
		Employee e4 = new Employee(4, "Pranav", 85456);
		Employee e5 = new Employee(5, "Sahil", 17556);
		
		//ADD EMPLOYEE TO ARRAYLIST
		emp.add(e5);
		emp.add(e4);
		emp.add(e3);
		emp.add(e2);
		emp.add(e1);
		
		Iterator<Employee> itr= emp.iterator();
		while(itr.hasNext())
		{
			System.out.println(itr.next());
			
		}
		System.out.println("-------------------");
		
		
		//UPDATE THE EMPLOYEE
		itr = emp.iterator();
		while(itr.hasNext())
		{
			Employee e = itr.next();
			
			if(e.getEmpId() == 2)
			{
				e.setEmpSalary(4512);
				e.setEmpName("Rahul");
				
			}
		}
		
		//REMOVE THE EMPLOYEE
		
		itr = emp.iterator();
		
		while(itr.hasNext())
		{
			Employee e = itr.next();	
			
			if(e.getEmpId() == 5)
			{
				itr.remove();
			}
			
		}
		System.out.println("Employee Removed Sucessfully...");
		
		
		//DISPLAY ALL EMPLOYEE
		itr = emp.iterator();
		
		while(itr.hasNext())
		{
			System.out.println(itr.next());
		}
		
		System.out.println("-------------------");
		//DISPLAY SPECIFIC EMPLOYEE
		itr = emp.iterator();
		
		while(itr.hasNext())
		{
			Employee e = itr.next();
			
			if(e.getEmpId() == 1)
			{
				System.out.println(e);
			}
		}
	}

}
