package Core;

public class String1 {

	public static void main(String[] args) {
		String str1 = "Java";
		String str2 = new String("Java");
		String str3 = "Java";
		
		System.out.println(str1.hashCode());
		System.out.println(str2.hashCode());
		
		System.out.println(str3==str1);

	}

}
