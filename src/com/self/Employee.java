package com.self;

public class Employee {

	int empId;
	String empName;
	int salary;
	
	
	public Employee(int empId, String empName, int salary) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.salary = salary;
	}


	@Override
	public String toString() {
		return "Employee [empId=" + empId + ", empName=" + empName + ", salary=" + salary + "]";
	}
	
	@Override
	public int hashCode() {
		// TODO Auto-generated method stub
		return empId;
	}
	
	@Override
	public boolean equals(Object obj) {
		Employee em = (Employee) obj;
		
		if(this.empId == em.empId)
		{
			return true;
		}
		return false;
	}
	
	
}
