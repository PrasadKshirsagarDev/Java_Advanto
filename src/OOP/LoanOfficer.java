package OOP;

public class LoanOfficer extends BankEmployee{

	long loanTarget;

	public LoanOfficer(int empId, String empName, long salary, long loanTarget) {
		super(empId, empName, salary);
		this.loanTarget = loanTarget;
	}
	
	public void showDetails()
	{
		super.showDetails();
		System.out.println("The loan Target is: "+loanTarget);
	}

}
