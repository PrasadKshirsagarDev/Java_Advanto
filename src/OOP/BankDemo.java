package OOP;

public class BankDemo {

	public static void main(String[] args) {
		Bank.bankName = "Bank Of Maharashtra";
		Bank.welcome();
		
		Bank user1 = new Bank("Janhavi", 74859612235125l, 20000, "Prasad@1234");
		user1.diplayAccountDetails();
		user1.deposit(5000);
		
		
		System.out.println("==============================");
		
		Bank user2 = new Bank("Prasad", 5486712358l, 50000, "Prasad1234");
		Bank.bankName = "Bank Of Maharashtra";
		user2.diplayAccountDetails();
		user2.withdraw(6000);
		
		System.out.println("=====================================");
		
		Bank user3 = new Bank("Snehal", 4587964123l, 5000, "prasad@1234");
		Bank.bankName = "Bank Of Maharashtra";
		user3.diplayAccountDetails();
		user3.deposit(500);
		user3.withdraw(7000);
		
		System.out.println("===============================");
		Bank.bankDetails();
		
		
		
				
		

	}

}
