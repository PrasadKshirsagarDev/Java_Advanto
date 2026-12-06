package OOP;

public class Employee {

	@Override
	public String toString() {
		return "Employee [empId=" + empId + ", salary=" + salary + ", department=" + department + ", name=" + name
				+ "]";
	}


	public int empId;
	private double salary;
	protected String department;
	String name;
	
	
	public Employee(int empId, double salary, String department, String name) {
		super();
		this.empId = empId;
		this.salary = salary;
		this.department = department;
		this.name = name;
	}


	public double getSalary() {
		return salary;
	}


	public void setSalary(double salary) {
		this.salary = salary;
	}
	
	
}
