package com.crud;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@EnableAutoConfiguration
@SpringBootApplication
public class ProductCrudApplication {

	public static void main(String[] args) {
		
		SpringApplication.run(ProductCrudApplication.class, args);

		System.out.println("1st");

	}

}
