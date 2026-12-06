package OOP;
public class BankEmployee {

	int EmpId;
	String EmpName;
	long Salary;
	
	public BankEmployee(int empId, String empName, long salary) {
		super();
		EmpId = empId;
		EmpName = empName;
		Salary = salary;
		
	}
	public void showDetails() {
		System.out.println("The emloyee Id is: "+EmpId);
		System.out.println("The Employee name is: "+EmpName);
		System.out.println("The Employee salary is: "+Salary);
	}
	
}
