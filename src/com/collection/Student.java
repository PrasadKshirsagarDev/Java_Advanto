package com.collection;

import java.util.ArrayList;

public class Student {

	public static void main(String[] args) {
		ArrayList<String> studName = new ArrayList<String>();
		
		studName.add("Prasad");
		studName.add("Janhavi");
		studName.add("Vedant");
		studName.add("Sahil");
		studName.add("Abhinav");
		
		System.out.println(studName.contains("Prasad"));
		System.out.println(studName.contains("Vaishnavi"));
		

	}

}
