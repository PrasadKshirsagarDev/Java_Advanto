package com.inputOutput;

import java.io.File;
import java.io.IOException;

public class BufferedDemo {

	public static void main(String[] args) throws IOException {
		
		File demo = new File("a.txt");
		
		if(demo.exists())
		{
			System.out.println("File Exist");
		}
		else
		{
			System.out.println("File does not Exist");
			demo.createNewFile();
		}
		
		File demo1 = new File("b.txt");
		
		if(demo1.exists())
		{
			System.out.println("File Exist");
		}
		else
		{
			System.out.println("File does not Exist");
			demo1.createNewFile();
		}

	}

}
