package com.example.demo.entity;

public class Course {

	int CourseId;
	String CourseName;
	String CourseDesc;
	

	public Course(int courseId, String courseName, String courseDesc) {
		super();
		CourseId = courseId;
		CourseName = courseName;
		CourseDesc = courseDesc;
	}

	public int getCourseId() {
		return CourseId;
	}

	public void setCourseId(int courseId) {
		CourseId = courseId;
	}

	public String getCourseName() {
		return CourseName;
	}

	public void setCourseName(String courseName) {
		CourseName = courseName;
	}

	public String getCourseDesc() {
		return CourseDesc;
	}

	public void setCourseDesc(String courseDesc) {
		CourseDesc = courseDesc;
	}

	
	@Override
	public String toString() {
		return "Course [CourseId=" + CourseId + ", CourseName=" + CourseName + ", CourseDesc=" + CourseDesc + "]";
	}

}
