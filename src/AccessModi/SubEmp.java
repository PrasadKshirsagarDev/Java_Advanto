package AccessModi;
import OOP.Employee;

public class SubEmp extends Employee{

	public static void main(String[] args) {

	SubEmp sub = new SubEmp(2, 20000, "Music", "Pranav");
	System.out.println(sub.empId);
	System.out.println(sub.getSalary());
	System.out.println(sub.department);
			
	}

	public SubEmp(int empId, double salary, String department, String name) {
		super(empId, salary, department, name);
	}

}
