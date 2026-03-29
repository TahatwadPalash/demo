package com.user.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.user.model.User;
import com.user.service.UserService;

@RestController
public class MainController {

	@Autowired
	private UserService userService;

	@RequestMapping("/")
	public String test() {
		return "hello";

	}

	@GetMapping("/GetAllUsres")
	public List<User> getallUser() {
		List<User> getuserlist = this.userService.Getuserlist();
		return getuserlist;

	}

	@GetMapping("/User/{id}")
	public User getUser(@PathVariable("id") long id) {
		User getUser = userService.GetUser(id);
		return getUser;

	}

	@PostMapping("/AddUser")
	public User CreateUser(@RequestBody User user) {

		User createUser = userService.CreateUser(user);
		return createUser;

	}

	@DeleteMapping("/DeleteUser/id")
	public void DeleteUser(@PathVariable long id) {

		userService.deleteUser(id);

	}

}
