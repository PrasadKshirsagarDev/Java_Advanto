package com.inputOutput;
import java.io.*;
public class FileHandling {

	public static void main(String[] args) throws IOException {
		File file = new File("user.txt");
		
		if(file.exists())
		{
			System.out.println("File Exist "+file.getName());
			System.out.println("File path: "+file.getPath());
			System.out.println("File Absolute Path: "+file.getAbsolutePath());
			System.out.println("Is Readable? "+file.canRead());
			System.out.println("Is Writable? "+file.canWrite());
			System.out.println("It is Directory? "+file.isDirectory());
			System.out.println("It is File? "+file.isFile());
			
			System.out.println("==================");
			//How to create Directory
			
			File file2 = new File("Abc");
			file2.mkdir();
			System.out.println("Directory Create successfully....");
			
			System.out.println("---Display list of File in Directory---");
			String FileList [] = file2.list();
			
			for(String str : FileList)
			{
				System.out.println(str);
			}
			
		}
		else
		{
			System.out.println("File does not Exist ");
			
			file.createNewFile();
			
			System.out.println("File is creating...");
			System.out.println("File Create sucessfully");
		}

	}

}
