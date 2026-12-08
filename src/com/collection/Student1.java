package com.collection;

public class Student1 {

	int stdId;
	String name;
	int rollNo;
	
	public Student1(int stdId, String name, int rollNo)
	{
		this.stdId = stdId;
		this.name = name;
		this.rollNo = rollNo;
	}

	@Override
	public String toString() {
		return "Student1 [stdId=" + stdId + ", name=" + name + ", rollNo=" + rollNo + "]";
	}
	
	
}
