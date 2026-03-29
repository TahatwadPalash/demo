package com.user.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.user.entity.User;
import com.user.service.userService;
import com.user.vo.ResponseTemplatevo;



@RestController
@RequestMapping("/Users")

public class UserController {

	@Autowired
	private userService userService;

	@PostMapping("/CreateUser")
	public ResponseEntity<User> CreateUser(@RequestBody User user) {
		User userr = userService.Createuser(user);
		return ResponseEntity.ok(userr);

	}

	@GetMapping("/{id}")
	public ResponseTemplatevo getUserwithDepartment(@PathVariable("id") long id) {
		return userService.getuserWithDepartment(id);

	}

	@GetMapping("/Get")
	public List<User> gettAlluser() {
		return userService.getallUser();
	}

	/*
	 * @ExceptionHandler(Exception.class) public String excep(Exception exp) {
	 * return "something went wrong please check"; }
	 */
}
