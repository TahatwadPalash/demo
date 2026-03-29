package com.user.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.user.model.User;
import com.user.repo.UserRepo;

@Service
public class UserService {

	public UserRepo UserRepo;

	public List<User> Getuserlist() {
		List<User> Getall = UserRepo.findAll();
		return Getall;

	}

	public User GetUser(Long UserId) {

		UserRepo.findById(UserId).get();

		return null;

	}

	public User CreateUser(User user) {
		UserRepo.save(user);
		return user;

	}

	public void deleteUser(long Userid) {
		User findById = UserRepo.findById(Userid).get();
		UserRepo.delete(findById);

	}
	
	public User EditUser(User user) {
		UserRepo.save(user);
		return user;

		
	}

}
