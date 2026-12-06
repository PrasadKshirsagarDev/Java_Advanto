package OOP;

import Core.Company;

public class CompanyDemo {

	public static void main(String[] args) {
		Company emp1 = new Company(1, 50000, "Prasad");
		Company emp2= new Company(2, 70000, "Pranav");
		Company emp3 = new Company(3, 60000, "Bhavika");
		
		Company.display();
		
		emp1.empDetails();
		System.out.println("---------------");
		
		emp2.empDetails();
		System.out.println("==============");
		
		emp3.empDetails();
		System.out.println();
		

	}

}
