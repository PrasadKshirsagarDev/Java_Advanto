package com.self;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class EmployeeDetails {

	public static void main(String[] args) {
		
		Employee emp1 = new Employee(101, "Prasad", 25000);
		Employee emp2 = new Employee(102, "Vedant", 30000);
		Employee emp3 = new Employee(103, "Sahil", 28000);
		Employee emp4 = new Employee(101, "Prasad", 25000);
		Employee emp5 = new Employee(104, "Sangram", 35000);

		Set<Employee> cont = new HashSet<Employee>();
		
		cont.add(emp1);cont.add(emp2);cont.add(emp3);cont.add(emp4);cont.add(emp5);
		
		Iterator<Employee> itr = cont.iterator();
		
		while(itr.hasNext())
		{
			Employee e = itr.next();
			
			System.out.println("Employee Id is: "+e.empId);
			System.out.println("Employee Name is: "+e.empName);
			System.out.println("Employee salary is: "+e.salary);
			System.out.println("===============================");
		}
	}

}
