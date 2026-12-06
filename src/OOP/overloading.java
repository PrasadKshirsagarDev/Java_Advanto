package OOP;

public class overloading {

	
	public void calc()
	{
		System.out.println("There is no arguments");
	}
	
	public void calc(int a, int b)
	{
		System.out.println(a+b);
	}
	
	public void calc(int a, float b)
	{
		System.out.println(a*b);
	}
	
	public void calc(float a, int b)
	{
		System.out.println(a-b);
	}
	public void calc(float a, long b)
	{
		System.out.println(a/b);
	}
	
	public static void main(String[] args) {
		
		overloading o = new overloading();
		o.calc();
		o.calc(2,2);
		o.calc(2, 2.5f);
		o.calc(2.5f, 2);
		o.calc(50.5f, 10l);
	}

}
