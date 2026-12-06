package Core;

public class Min_Max {

	public static void main(String[] args) {
		int arr[]= {50,52,65,32,30};
		
		int highest = arr[0];
		int lowest = arr[0];
		
		for(int i=0; i<arr.length; i++)
		{
			if(highest<arr[i])
			{
				highest=arr[i];
			}
			if(lowest>arr[i]) {
				lowest=arr[i];
			}
			
		}
		System.out.println("The highest number is: "+highest);
		System.out.println("The lowest number is: "+lowest);

	}

}
