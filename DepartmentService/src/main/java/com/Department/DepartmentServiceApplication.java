package com.Department;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DepartmentServiceApplication {

	public static void main(String[] args) {
		System.out.println("1");
		SpringApplication.run(DepartmentServiceApplication.class, args);
		System.out.println("2");
	}

}
