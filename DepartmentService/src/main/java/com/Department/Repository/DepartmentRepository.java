package com.Department.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestMapping;

import com.Department.entity.Department;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long>{

}
