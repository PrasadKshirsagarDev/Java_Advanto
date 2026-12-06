package OOP;

public class BranchManager extends BankEmployee{

	String branchName;

	public BranchManager(int empId, String empName, long salary, String branchName) {
		super(empId, empName, salary);
		this.branchName = branchName;
	}
	
	public void showDetails()
	{
		super.showDetails();
		System.out.println("The Branch Name is: "+branchName);
		
	}
}
