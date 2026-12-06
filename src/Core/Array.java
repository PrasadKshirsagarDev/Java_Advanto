package Core;

public class Array {

	public static void main(String[] args) {
		int arr [] = {10,20,30,40,50,60,70,80,90};
		
		for(int i = 0; i<3; i++)
		{
			System.out.print(arr[i]+" ");
		}
		System.out.println();
		for(int i=7; i<=8; i++)
		{
			System.out.print(arr[i]+" ");
		}
		for(int i=3; i<=3; i++)
		{
			System.out.println(arr[i]);
		}
		
		for(int i=6; i>=4; i--)
		{
			System.out.print(arr[i]+" ");
		}
		
	}

}
