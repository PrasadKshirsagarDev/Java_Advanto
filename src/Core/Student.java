package Core;

public class Student {

	public static void main(String[] args) {
		String sub[] = {"Marathi ","English ","Maths  ","Java   ","Hindi "};
		
		for(int i=0; i<sub.length;i++)
		{
			System.out.print(sub[i]);
		}
		System.out.println();
		
		int marks [][] = {{78,50,90},{75,86},{78,85,96,86,94}};
		
		for(int r=0; r<marks.length; r++)
		{
			for(int c=0;c<marks[r].length; c++)
			{
				System.out.print(marks[r][c]+"      ");
			}
			System.out.println();
		}
		
	}

}
