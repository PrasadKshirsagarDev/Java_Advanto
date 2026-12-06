package OOP;

public class Bank {

	String userName;
	String holderName;
	long accNo;
	String acctype;
	double accBalance;
	
	static String bankName;
	static int totalAccounts;
	
	
	
	public Bank(String holderName, long accNo,  int accBalance, String userName) {
		super();
		this.holderName = holderName;
		this.accNo = accNo;
		this.accBalance = accBalance;
		this.userName = userName;
		
		if(userName.length()>8)
		{
			if(userName.contains("@") || userName.contains("#") || userName.contains("&"))
			{
				if(!userName.equals(userName.toUpperCase()) && !userName.equals(userName.toLowerCase()))
				{
					System.out.println("Username is: "+userName);
				}
				else {
					System.out.println("User should be contains at least 1 Capital Letter!!!");
				}
			}
			else
			{
				System.out.println("User Name should conntians at least 1 special Character");
			}
		}
		else
		{
			System.out.println("Username at least Conntains 8 characters");
		}
		
		totalAccounts++;
	}

	public void diplayAccountDetails()
	{
			System.out.println("The account Holder name is: "+holderName);
			System.out.println("The Account number is: "+accNo);
			System.out.println("The Account balance is: "+accBalance );
	}
	public void deposit(double amount)
	{
		accBalance = accBalance+amount;
		System.out.println("The depostied amount is: "+amount);
		System.out.println("The updated amount is:  "+accBalance);
		
	}
	
	public void withdraw(double withdrawAmount)
	{
		if(withdrawAmount>0 && accBalance>=withdrawAmount)
		{
			accBalance=accBalance-withdrawAmount;
			System.out.println("The withdraw amount is: "+withdrawAmount);
			System.out.println("The updated amount is: "+accBalance);
		}
		else {
			System.out.println("Insufficient Balance...");
		}
	}
	public static void welcome()
	{
		System.out.println("Welcome to "+bankName);
		System.out.println();
	}
	
	public static void bankDetails()
	{
		System.out.println("Bank name: "+bankName);
		System.out.println("Total Bank accounts are: "+totalAccounts);
	}
}
