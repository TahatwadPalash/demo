package com.user.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.user.entity.User;
import com.user.repository.UserRepository;
import com.user.vo.Department;
import com.user.vo.ResponseTemplatevo;

@Service
public class userService {

	@Autowired
	private UserRepository userRepo;

	@LoadBalanced
	RestTemplate restTemplate = new RestTemplate();

	public User Createuser(User user) {
		User saveuser = userRepo.save(user);
		return saveuser;

	}

	public List<User> getallUser() {

		return userRepo.findAll();

	}

	public ResponseTemplatevo getuserWithDepartment(long id) {

	
		ResponseTemplatevo vo = new ResponseTemplatevo();

		User user = userRepo.findById(id).get();

		Department department = restTemplate.getForObject(
				"http://localhost:8082/Departments/Department/" + user.getDepartmentId(), Department.class);

		vo.setUser(user);
		vo.setDepartment(department);

		return vo;

	}

}
