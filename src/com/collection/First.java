package com.collection;

import java.util.ArrayList;

public class First {
	public static void main(String[] args) {
		
		ArrayList<String> arrayList = new ArrayList<String>();
		
		//System.out.println(arrayList);
		
		arrayList.add("Mumbai");
		arrayList.add("Pune");
		arrayList.add("Nashik");
		
		System.out.println(arrayList);
		
		arrayList.add(0, "Nagpur");
		
		System.out.println(arrayList);
		
		System.out.println("Size is: "+arrayList.size());
		System.out.println("-------------");
		
		ArrayList<String> arrayList2 = new ArrayList<String>();
		
		arrayList2.addAll(arrayList);
		
		System.out.println(arrayList2);
		
		arrayList2.add("London");
		arrayList2.add("Paris");
		arrayList2.add("New York");
		arrayList2.add("Bangkok");
		
		System.out.println(arrayList2);
		
		System.out.println("--------------");
		
		ArrayList<String> arrayList3 = new ArrayList<String>();
		
		arrayList3.add("India");
		arrayList3.add("China");
		
		arrayList3.addAll(1, arrayList2);
		
		System.out.println(arrayList3);
				
	}
}
