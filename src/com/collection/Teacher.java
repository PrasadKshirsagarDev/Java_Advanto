package com.collection;

public class Teacher {

	int tacherNo;
	String teacherName;
	String teacherAddress;
	public Teacher(int tacherNo, String teacherName, String teacherAddress) {
		super();
		this.tacherNo = tacherNo;
		this.teacherName = teacherName;
		this.teacherAddress = teacherAddress;
	}
	@Override
	public String toString() {
		return "Teacher [tacherNo=" + tacherNo + ", teacherName=" + teacherName + ", teacherAddress=" + teacherAddress
				+ "]";
	}
	
	
}
