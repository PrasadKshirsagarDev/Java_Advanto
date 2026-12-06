package OOP;

public class Fruit_Main {

	public static void main(String[] args) {
		
		Fruit apple = new Fruit();
		apple.name = "Apple";
		apple.price = 200;
		apple.Apple();
		
		Fruit orange = new Fruit();		
		orange.name = "Orange";
		orange.price = 250;
		orange.Orange();
	
	}

}
class Fruit
{
	String name;
	int price;
	
	public void Apple()
	{
		System.out.println("He is Eating an "+name);
		System.out.println("The Price of the Apple is: "+price);
	}
	public void Orange()
	{
		System.out.println("He is Eating an "+name);
		System.out.println("The Price of the Orange is: "+price);
	}
}
