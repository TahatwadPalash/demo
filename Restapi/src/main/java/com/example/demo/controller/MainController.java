package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.AutoConfigureOrder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Course;
import com.example.demo.service.Courseinter;

@RestController
public class MainController {

	@Autowired
	private Courseinter Courseinter;

	@GetMapping(value = "/view")
	public String view() {
		System.out.println("1");
		return "This is Home Page";

	}

	@GetMapping("/Courses")
	public List<Course> GetCourses() {
		System.out.println("Get All courses");
		List<Course> getAllCourses = Courseinter.GetAllCourses();
		return getAllCourses;

	}

	@GetMapping("/Courses/{courseid}")
	public Course GetCourse(@PathVariable int courseid) {
		Course getSingleCourse = this.Courseinter.GetSingleCourse(courseid);
		return getSingleCourse;

	}

	@PostMapping("/AddCourse")
	public Course AddOurse(@RequestBody Course course) {
		Course addCourse = this.Courseinter.AddCourse(course);
		return addCourse;

	}

	@PutMapping("/Course")
	public Course Updatecourse(@RequestBody Course course) {

		return this.Courseinter.UpddateCourse(course);

	}
	
	@DeleteMapping("/Courses/{cid}")
	public Course DeleteCourse(@PathVariable int cid) {
		Course deleteCourse = this.Courseinter.DeleteCourse(cid);
		return deleteCourse;

	}

}
