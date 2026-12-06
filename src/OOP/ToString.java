package OOP;

public class ToString {

	public static void main(String[] args) {
		
		Students std1 = new Students(20, "Prasad");
		System.out.println(std1);
		
		Students std2 = new Students(21, "Pranav");
		System.out.println(std2);
		
		System.out.println(std1.hashCode());
		
	}

}
class Students
{
	int rollNo;
	String name;
	
	public Students(int rollNo, String name)
	{
		this.rollNo=rollNo;
		this.name=name;
	}
	public String toString()
	{
		return "Student name is:"+name+ " Student rollNo is: "+rollNo;
				
	}
	}
