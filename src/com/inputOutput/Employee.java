package com.inputOutput;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Scanner;


public class Employee {

	public static void main(String[] args) throws Exception{
		
		File emp = new File("employee.txt");
		emp.createNewFile();
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Employee ID: ");
		int id = sc.nextInt();
		sc.nextLine();
		
		System.out.println("Enter Employee Name: ");
		String name= sc.nextLine();
		
		System.out.println("Enter Employee Salary: ");
		int sal = sc.nextInt();
		
		FileOutputStream write = new FileOutputStream(emp);
		write.write(("Employee Id:"+id).getBytes());
		write.write(("\nEmployee Name is: "+name).getBytes());
		write.write(("\nEmployee Salary is: "+sal).getBytes());
		write.close();
		
		 
		
		FileInputStream read = new FileInputStream(emp);
		int data;
		
		while((data = read.read())!=-1)
		{
			System.out.print((char)data);
		}
		read.close();sc.close();
		System.out.println("\n---------Employee Details----------");
		System.out.println("Employee Id is: "+id);
		System.out.println("Employee Name is: "+name);
		System.out.println("Employee salary is: "+sal);
		
		
		System.out.println("\n--------File Details-------");
		System.out.println("File name is: "+emp.getName());
		System.out.println("Length of file is: "+emp.length());
		System.out.println("Is this file is Readable? "+emp.canRead());
		System.out.println("Is this File is Writable? "+emp.canWrite());
		System.out.println("The path of the file is: "+emp.getPath());
		System.out.println("The Absolute path of File is: "+emp.getAbsolutePath());
		System.out.println("Is this file is Exist? "+emp.exists());
		
		
		
		
	}

}
