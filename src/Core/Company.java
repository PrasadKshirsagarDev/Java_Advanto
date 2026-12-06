package Core;

public class Company {

	int empId;
	long salary;
	String empName;
	static String comName;
	
	public Company(int empId, long salary, String empName) {
		super();
		this.empId = empId;
		this.salary = salary;
		this.empName = empName;
	}
	
	static
	{
		comName = "Infosys";
	}
	public static void display()
	{
		System.out.println("Company Name is: "+comName);
	}
	
	public void empDetails()
	{
		System.out.println("Employee name is:"+empName);
		System.out.println("Employee Id is: "+empId);
		System.out.println("Employee salay is: "+salary);
	}
}
