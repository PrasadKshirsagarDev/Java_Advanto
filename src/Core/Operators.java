package Core;

public class Operators {

	public static void main(String[] args) {
		System.out.println("-----Unary operators-----");

		int a = 20;
		int b = a;
		int c = 30;
		a++;
		System.out.println(a);
		--a;
		System.out.println(a);
		b--;
		System.out.println(b);
		++b;
		System.out.println(b);
		
		System.out.println("-----Binary Operators-----");
		
		System.out.println();
		System.out.println("1. Arithmatic Operators");
		
		System.out.println("Addition is: "+ (a+c));
		System.out.println("Substraction is: "+ (a-c));
		System.out.println("Division is: "+ (a/c));
		System.out.println("Multiplication is: "+ (a*c));
		System.out.println("Modulus is: "+ (a%c));
		System.out.println();
		
		System.out.println("2. Arithmatic Assignament Operators");
		
		System.out.println("Value of A = "+(a+=a));
		
		System.out.println();
		
		System.out.println("3.Relational Operators");
		
		if(a<18) {
		System.out.println("Not Eligible for Voting");
		}
		else {
			System.out.println("Eligible For vote");
		}
		
		if(a==c)
		{
			System.out.println("A & C are Same");
		}
		else {
			System.out.println("A & C aer not same");
		}
		System.out.println();
		
		System.out.println("4.Logical Operators");
		
		if(b<c && c>b)
		{
			System.out.println("Everithing is Fine");
		}
		else {
			System.out.println("Nothinsg is fine");
		}
		
		if(b>c || c>b)
		{
			System.out.println("This is true");
		}
		else
		{
			System.out.println("This is false");
		}
	}

}
