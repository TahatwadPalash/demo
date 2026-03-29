package com.user.vo;

import com.user.entity.User;


public class ResponseTemplatevo {

	private User user;
	private Department department;
	
		
	public ResponseTemplatevo() {
		super();
		// TODO Auto-generated constructor stub
	}




	public ResponseTemplatevo(User user, Department department) {
		super();
		this.user = user;
		this.department = department;
	}




	public User getUser() {
		return user;
	}




	public void setUser(User user) {
		this.user = user;
	}




	public Department getDepartment() {
		return department;
	}




	public void setDepartment(Department department) {
		this.department = department;
	}
	
	
	
	
	
	
	
}
