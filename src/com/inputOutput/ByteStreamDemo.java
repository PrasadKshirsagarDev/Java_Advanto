package com.inputOutput;
import java.io.*;
public class ByteStreamDemo {

	public static void main(String[] args) throws IOException {
		
		File file = new File("app.txt");
		
		if(file.exists())
		{
			System.out.println("File Exist, File name: "+file.getName());
			
			//Write a data into File using Byte Stream
			
			String text1 = "I am Java User, learning IO in Java";
			// FileOutputStream---> Byte Code---> Binary data
			//String converted into Byte
			byte b [] = text1.getBytes();
			FileOutputStream fileoptStream = new FileOutputStream(file, false);
			fileoptStream.write(b);
			System.out.println("Data Written...");
			
			String text2 = "IO in java stream Based";
			byte b1 [] = text1.getBytes();
			fileoptStream.write(b1);
			System.out.println("Data Append");
			
			System.out.println("--Read Data--");
			FileInputStream fileinpStream = new FileInputStream(file);
			//file will be Read upto -1
			
			int data; 
			
			while((data=fileinpStream.read())!=-1)
			{
				System.out.println((char)data);
			}
			fileinpStream.close();
			fileoptStream.close();
			
		}
		else
		{
			System.out.println("File is not Exist");
			file.createNewFile();
			System.out.println("File Created");
		}
	}

}
