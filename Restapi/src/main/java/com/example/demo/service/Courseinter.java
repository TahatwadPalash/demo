package com.example.demo.service;

import java.util.List;

import com.example.demo.entity.Course;

public interface Courseinter {

	public List<Course> GetAllCourses();

	public Course GetSingleCourse(int courseid);

	public Course AddCourse(Course Course);

	public Course UpddateCourse(Course course);
	
	public Course DeleteCourse (int cid);



}
