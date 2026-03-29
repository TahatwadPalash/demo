package com.Department.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Department.Repository.DepartmentRepository;
import com.Department.entity.Department;

@Service
public class DepartmentService {

	@Autowired
	private DepartmentRepository departmentRepo;

	public Department saveDepartment(Department depart) {
		System.out.println("Serviceeeeeee :  save department");
		return departmentRepo.save(depart);

	}

	public Department findDepartmentById(long Departid) {
		System.out.println("Serviceeeeeee :  Get department by id");
		return departmentRepo.findById(Departid).get();
	}

	public List<Department> GetAllDepartment() {
		List<Department> findAll = departmentRepo.findAll();
		return findAll;
	}
}
