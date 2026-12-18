package com.inputOutput;
import java.io.*;
import java.util.Scanner;
public class SecreteMessage {

	public static void main(String[] args) throws Exception {
		File sec = new File("secrete.txt");
		
		sec.createNewFile();
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Please Enter the Secrete Message: ");
		String msg = sc.nextLine();
		
		FileOutputStream out = new FileOutputStream(sec);
		out.write(msg.getBytes());
		
		FileInputStream in = new FileInputStream(sec);
		int data; 
		while((data = in.read())!=-1)
		{
			System.out.println((char)data);
		}
		out.close();in.close();
		
		System.out.println("File name is: "+sec.getName());
		System.out.println("File Length: "+sec.length());
		System.out.println("Is file is Readable? "+sec.canRead());
		System.out.println("Can we Write in this File? "+sec.canWrite());
		System.out.println("Path of File is: "+sec.getPath());
		System.out.println("Absolute path is: "+sec.getAbsolutePath());
		System.out.println("Is this File is Exist? "+sec.exists());
		System.out.println("Is this File? "+sec.isFile());
		System.out.println("Is this a Directory? "+sec.isDirectory());
		
		sc.close();
	}

}
