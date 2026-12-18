package com.inputOutput;
import java.io.*;
public class ImgReadWrite {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
				//Image Read from source
				FileInputStream fis=new FileInputStream("RohitSharma.jpg");
				
				//Write Image to destination
				FileOutputStream fos=new FileOutputStream("RohitSharmaCopy.jpg");
				
				//read()-->int-->-1
				int imgdata;
				while((imgdata=fis.read())!=-1)
				{
					fos.write(imgdata);
				}
				System.out.println("Image Copy !!!");
				fis.close();fos.close();

	}

}
