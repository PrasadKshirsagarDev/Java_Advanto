package Core;

public class Add_Matrix {

	public static void main(String[] args) {
		int arr1 [][] = {{1,2},{4,5}};
		
		for(int r=0; r<arr1.length; r++) {
			
			for(int c=0; c<arr1[r].length;c++)
			{
				System.out.print(arr1[r][c]+" ");
			}
			System.out.println();
		}
		System.out.println("-----------");
		
		int arr2[][] = {{10,20},{40,50}};
		
		for(int r=0; r<arr2.length; r++) {
			
			for(int c=0; c<arr2[r].length;c++)
			{
				System.out.print(arr2[r][c]+" ");
			}
			System.out.println();
		}
		System.out.println("---------");
		int add [][] = new int [2][2];
		
		for(int i=0;i<add.length; i++)
		{
			for(int j=0; j<2; j++) {
		   add[i][j] = arr1[i][j] + arr2[i][j]; 
		   System.out.print(add[i][j]+" ");
			}
			System.out.println();
		}
		

	}

}
