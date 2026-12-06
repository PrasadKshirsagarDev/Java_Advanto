package OOP;

public class BankEmployeeDemo {

	public static void main(String[] args) {
		BankEmployee bank = new BankEmployee(10, "Prasad", 50000);
		bank.showDetails();
		System.out.println("----------------");
		
		LoanOfficer loan = new LoanOfficer(11, "Pranav", 50000, 5000000);
		loan.showDetails();
		System.out.println("----------------");
		
		Cashier cash = new Cashier(12,"Vedant",60000, 3);
		cash.showDetails();
		System.out.println("----------------");
		
		BranchManager branch = new BranchManager(13, "Sahil", 50000, "Hadapsar");
		branch.showDetails();
		
		
				
	}

}
