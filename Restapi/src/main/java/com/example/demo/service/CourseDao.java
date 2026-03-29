package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Course;

@Service
public class CourseDao implements Courseinter {

	List<Course> CourseList;

	public CourseDao() {

		CourseList = new ArrayList<>();
		CourseList.add(new Course(1, "Java", "this is for java"));
		CourseList.add(new Course(2, "HTML", "this is for HTML"));
	}

	@Override
	public List<Course> GetAllCourses() {

		ArrayList<Course> list = new ArrayList<>();

		/*
		 * list.add(new Course(3, "js", "Java Script")); list.add(new Course(4,
		 * "Camunda", "BPMN Process"));
		 */

		return CourseList;
	}

	@Override
	public Course GetSingleCourse(int courseid) {
		Course c = null;

		for (Course course : CourseList) {

			if (course.getCourseId() == courseid) {
				c = course;
				break;

			}
		}
		return c;
	}

	@Override
	public Course AddCourse(Course Course) {
		CourseList.add(Course);
		return Course;
	}

	@Override
	public Course UpddateCourse(Course course) {

		CourseList.add(course);
		return course;

	}

	@Override
	public Course DeleteCourse(int cid) {

		Course c = null;

		for (Course course : CourseList) {

			if (course.getCourseId() == cid) {
				c = course;
				break;

			}
		}
		return c;
	}

}
