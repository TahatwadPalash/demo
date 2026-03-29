package com.stream.Student;

public class Student {

	int StudId;
	String StudName;
	int marks;

	public Student(int studId, String studName, int marks) {
		super();
		StudId = studId;
		StudName = studName;
		this.marks = marks;
	}

	public int getStudId() {
		return StudId;
	}

	
	public void setStudId(int studId) {
		StudId = studId;
	}

	public String getStudName() {
		return StudName;
	}

	public void setStudName(String studName) {
		StudName = studName;
	}

	public int getMarks() {
		return marks;
	}

	public void setMarks(int marks) {
		this.marks = marks;
	}
	
	
	@Override
	public String toString() {
		return "Student [StudId=" + StudId + ", StudName=" + StudName + ", marks=" + marks + "]";
	}


}
