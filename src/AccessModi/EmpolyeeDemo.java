package AccessModi;

import OOP.Employee;

public class EmpolyeeDemo {

	public static void main(String[] args) {
		Employee emp1 = new Employee(1, 50000, "Sports", "Prasad");
		
		System.out.println(emp1.empId);
		System.out.println(emp1.getSalary());
		System.out.println();
		
	}

}
