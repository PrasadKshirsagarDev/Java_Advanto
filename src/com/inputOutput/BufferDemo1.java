package com.inputOutput;
import java.io.*;
	

public class BufferDemo1 {

	public static void main(String[] args) throws Exception {
		
		BufferedInputStream br= new BufferedInputStream(new FileInputStream(new File("a.txt")));
		BufferedOutputStream bro = new BufferedOutputStream(new FileOutputStream(new File("b.txt")));
		
		int data;
		
		while((data = br.read())!=-1)
		{
			bro.write(data);
		}
		System.out.println("Data read and wrtie in Chunks!!!");
		br.close();bro.close();
	}
}
