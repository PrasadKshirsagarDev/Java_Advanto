package Scanner_Class;
import java.util.*;
public class ScannerDemo {

	public static void main(String[] args) {
	
		
			// TODO Auto-generated method stub
			//connect JVM to std I/p devices
			Scanner scanner=new Scanner(System.in);
			
			System.out.print("Enter Age?");
			int age=scanner.nextInt();
			
			System.out.print("Enter Name?");
			String name=scanner.next();
		
			System.out.print("Are you Student or not?");
			boolean b = scanner.nextBoolean();
			
			System.out.print("Enter salary");
			float salary=scanner.nextFloat();
			
			
			System.out.println(b);
			System.out.println("Person Name :"+name);
			System.out.println("Person Age :"+age);
			System.out.println("Person Salary :"+salary);
			
			

		}


	}
	
	

		

