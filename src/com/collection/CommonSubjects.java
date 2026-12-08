package com.collection;

import java.util.HashSet;
import java.util.Set;

public class CommonSubjects {

	public static void main(String[] args) {
		Set<String> student1 = new HashSet<String>();
		
		student1.add("C");
		student1.add("Java");
		student1.add("Python");
		
		Set<String> student2 = new HashSet<String>();
		
		student2.add("C++");
		student2.add("Java");
		student2.add("JavaScript");
		
		//Common Subject
		
		Set<String> comsub = new HashSet<String>(student1);
		comsub.retainAll(student2);
		System.out.println("Common Subject: "+comsub);
		
		//Unique Subject
		Set<String> uniquesub = new HashSet<String>(student1);
		uniquesub.addAll(student2);
		System.out.println("All Subjects: "+uniquesub);
		
		//Subject study by only Student 1
		Set<String> subRead = new HashSet<String>(student1);
		subRead.removeAll(student2);
		System.out.println("Only Subject Read by Student 1 is: "+subRead);
		

	}

}
