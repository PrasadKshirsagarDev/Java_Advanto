package com.student;

public class StudentDashboard {
 public static void main(String [] args)
 {
	 student s= new student();
	 s.display();
 }
}
class student
{
public void display() {
	StringBuilder name = new StringBuilder("Prasad");
	name.reverse();
	System.out.println(name);
	
	
}	
}