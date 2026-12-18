package com.inputOutput;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Scanner;

public class Student {

	public static void main(String[] args) throws Exception{
		
		File stud = new File("student_notes.txt");
		stud.createNewFile();
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Student Name: ");
		String msg =sc.nextLine();
		
		System.out.println("Enter secrete Message:" );
		String msg1 = sc.nextLine();
		
		FileOutputStream write = new FileOutputStream(stud);
		write.write(msg.getBytes());
		write.write(msg1.getBytes());
		
		write.close();
		System.out.println("Data Saved SuccessFully...");
		
		FileInputStream read = new FileInputStream(stud);
		System.out.println("----Student Secrete Message----");
		
		int data;
		while((data = read.read())!=-1)
		{
			System.out.println((char)data);
		}
		read.close();
	}

}
