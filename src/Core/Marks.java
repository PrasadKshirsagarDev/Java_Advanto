package Core;

public class Marks {

	public static void main(String[] args) {
		int marks [] = {85,89,88,75,68};
		int highest= marks[0];
		
		for(int itr:marks)
		{
			System.out.println(itr);
			
			if(itr>highest)
			{
				highest = itr;
			}
			
		}
		System.out.println("The highest marks are: "+highest);
		

	}

}
