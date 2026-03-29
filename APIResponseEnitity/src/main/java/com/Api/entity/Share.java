package com.Api.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Share {

	@Id
	int Shareid;
	String ShareName;
	String SharePrice;
	
	
	
	public Share() {
		super();
	}

	public int getShareid() {
		return Shareid;
	}

	public void setShareid(int shareid) {
		Shareid = shareid;
	}

	public String getShareName() {
		return ShareName;
	}

	public void setShareName(String shareName) {
		ShareName = shareName;
	}

	public String getSharePrice() {
		return SharePrice;
	}

	public void setSharePrice(String sharePrice) {
		SharePrice = sharePrice;
	}

	public Share(int shareid, String shareName, String sharePrice) {
		super();
		Shareid = shareid;
		ShareName = shareName;
		SharePrice = sharePrice;
	}
	
	
}
