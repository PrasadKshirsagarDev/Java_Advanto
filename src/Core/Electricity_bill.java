package Core;

public class Electricity_bill {

	public static void main(String[] args) {
		int unit = 400;
		int bill;
		 if(unit>300)
		 {
			 bill = unit*5;
			 System.out.println("The Electricity bill is: "+bill);
		 }
		 else if(unit>=300 && unit>=150)
		 {
			 bill = unit*4;
			 System.out.println("The Electricity bill is: "+bill);
		 }
		 else if(unit>150 && unit>=100)
		 {
			 bill = unit*3;
			 System.out.println("The Electricity bill is: "+bill);
			 }
		 else
		 {
			 bill = unit*2;
			 System.out.println("The electricity bill is: "+bill);
		 }
	}
	

}
