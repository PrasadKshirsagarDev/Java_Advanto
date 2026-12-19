package com.inputOutput;


import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class SerializableDemo {

	public static void main(String[] args) throws Exception{
		
		Employee1 emp = new Employee1(123, "Prasad", "Java Developer", 20000);
		System.out.println(emp);
		
		// Serialization means converting the object into byte to share with someone
		FileOutputStream fos = new FileOutputStream("employee.txt");
		ObjectOutputStream oos = new ObjectOutputStream(fos);
		oos.writeObject(emp);
		oos.close();
		
		//Deserialization Read state of an object
		
		FileInputStream fis = new FileInputStream("employee.txt");
		ObjectInputStream ois = new ObjectInputStream(fis);
		Employee1 e = (Employee1) ois.readObject();
		System.out.println(e);
		
		

	}

}
