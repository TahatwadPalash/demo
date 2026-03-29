package com.user.model;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.springframework.boot.autoconfigure.domain.EntityScan;


@Table
@Entity
@EntityScan("com.user.model")
public class User {

	@Id
	long User_ID;
	String User_NAME;
	String User_Address;

	public long getUser_ID() {
		return User_ID;
	}

	public void setUser_ID(long user_ID) {
		User_ID = user_ID;
	}

	public String getUser_NAME() {
		return User_NAME;
	}

	public void setUser_NAME(String user_NAME) {
		User_NAME = user_NAME;
	}

	public String getUser_Address() {
		return User_Address;
	}

	public void setUser_Address(String user_Address) {
		User_Address = user_Address;
	}

}
