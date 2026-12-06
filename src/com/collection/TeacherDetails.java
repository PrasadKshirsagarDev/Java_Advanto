package com.collection;

import java.util.Enumeration;
import java.util.Vector;

public class TeacherDetails {

	public static void main(String[] args) {
		
		TeacherDetails td = new TeacherDetails();
		td.addInput();
		td.display();

	}
	
	Vector<Teacher> teacher = new Vector<Teacher>();
	
	public void addInput()
	{
		Teacher teach1 = new Teacher(1, "Minakshi Mam", "Kothrud");
		Teacher teach2 = new Teacher(2, "Diksha Mam", "Karve Nagar");
		Teacher teach3 = new Teacher(3, "Suhas Sir", "Katraj");
		
		
		
		teacher.add(teach1);
		teacher.add(teach2);
		teacher.add(teach3);
	}
	
	public void display()
	{
	Enumeration<Teacher>	enm = teacher.elements();
	
	while(enm.hasMoreElements())
	{

		Teacher teacher = enm.nextElement();
		
		System.out.println("Teacher no is: "+teacher.tacherNo);
		System.out.println("Teacher Name is: "+teacher.teacherName);
		System.out.println("Teacher Address is: "+teacher.teacherAddress);
		
		System.out.println("----------------------");
	}
	
}
}
