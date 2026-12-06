package Core;

public class Insert {

	public static void main(String[] args) {
		int arr[] = {50,40,20,10,70,30,60};
		int asc = arr[0];
		
		for(int i=0; i<arr.length; i++)
		{
			for(int j=i=1; j<arr.length; j++) {
				
			if(arr[i]>arr[j]) {
				asc = arr[i];
			System.out.print(asc+" ");
			}
			}
		}
	}

}
