package com.collection;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class StudentDetails {

	public static void main(String[] args) {
		
		Student1 std1 = new Student1(1,"Prasad",23);
		Student1 std2 = new Student1(2,"Vedant",22);
		Student1 std3 = new Student1(1,"Prasad",23);
		
		Set<Student1> stud = new HashSet<Student1>();
		
		stud.add(std1);

		
		
		Set<Student1> stud1 = new HashSet<Student1>();
		stud1.add(std3);
		
		Set<Student1> det = new HashSet<Student1>(stud);
		det.retainAll(stud1);
		
		
	}

}
