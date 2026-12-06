package OOP;

public class Cashier extends BankEmployee{

	int totalCounter;

	public Cashier(int empId, String empName, long salary, int totalCounter) {
		super(empId, empName, salary);
		this.totalCounter = totalCounter;
	}
	
	public void showDetails()
	{
		super.showDetails();
		System.out.println("The total Counter of Cashier is: "+ totalCounter);
	}
}
