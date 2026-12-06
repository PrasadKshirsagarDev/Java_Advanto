package Core;

public class HIghest_marks {

	public static void main(String[] args) {
		int marks [] = {89,85,90,79,96};
		int highest = marks[0];
		for(int temp:marks)
		{
			System.out.println(temp);
			
			if(temp>highest)
			{
				highest = temp;
			}
		}
		System.out.println("The Highest number is: "+highest);

	}

}
