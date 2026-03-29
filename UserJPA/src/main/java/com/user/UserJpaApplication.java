package com.user;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;


@SpringBootApplication(scanBasePackages={
"com.user.service","com.user.repo,com.user.model"})
public class UserJpaApplication {

	public static void main(String[] args) {
		System.out.println("hello");
		SpringApplication.run(UserJpaApplication.class, args);
		System.out.println("hello2");
	}

}
