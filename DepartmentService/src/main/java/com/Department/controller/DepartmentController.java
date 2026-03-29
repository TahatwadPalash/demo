package com.Department.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Department.entity.Department;
import com.Department.service.DepartmentService;

@RestController
@RequestMapping("/Departments")
public class DepartmentController {

	@Autowired
	private DepartmentService departservice;

	@PostMapping("/SaveDepartment")
	public Department saveDepartment(@RequestBody Department depart) {
		System.out.println("controller :  save department");
		return departservice.saveDepartment(depart);

	}

	@GetMapping("/Department/{DepartId}")
	public Department findDepartmentByid(@PathVariable Long DepartId) {
		System.out.println("controller :  find by id department");
		return departservice.findDepartmentById(DepartId);
	}
	
	@GetMapping("/Get")
	public List<Department> getalldeDepartments(){
		List<Department> getAllDepartment = departservice.GetAllDepartment();
		return getAllDepartment;
	}

}
