package com.collection;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class StudentDetails {

	public static void main(String[] args) {
		
		Student1 std1 = new Student1(1,"Prasad",23);
		Student1 std2 = new Student1(2,"Vedant",22);
		Student1 std3 = new Student1(3,"Prasad",23);
		
		Set<Student1> stud = new HashSet<Student1>();
		stud.add(std1);
		stud.add(std2);
		stud.add(std3);
		
		Iterator<Student1> enm = stud.iterator();
		
		while(enm.hasNext())
		{
			
			Student1 s = enm.next();
			System.out.println("Student id is: "+s.stdId);
			System.out.println("Student name is: "+s.name);
			System.out.println("Student Roll No. is: "+s.rollNo);
			System.out.println("-------------------");
		}
	
	}

}
