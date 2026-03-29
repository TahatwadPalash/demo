package com.Api.DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.Api.entity.Share;

import ch.qos.logback.core.status.Status;

@Service
public class ShareDao {

	@Autowired
	private com.Api.Repo.ShareRepo ShareRepo;

	public List<Share> GetShare() {

		List<Share> findAll = ShareRepo.findAll();
		return findAll;

	}

	public Share AddShare(Share share) {

		Share Save = ShareRepo.save(share);

		return Save;

	}
	
	public Share getSharebyid(int shareid) {
		Share getshare = ShareRepo.findById(shareid).get();
		return getshare;
		
	}
	//for put
	public Share UpdateShare(Share share) {
		Share updateshare = ShareRepo.save(share);
		return share;
		
	}
	
	//for patch
	public Share UpdateSharepatch(int shareid, Share share) {
		System.out.println("daoooooo 11111111111");
		Share shareidd = ShareRepo.findById(shareid).get();
		System.out.println("daoooooo 222");
		Share updatesharepatch = ShareRepo.save(shareidd);
		System.out.println("daoooooo 3333333333");
		return updatesharepatch;
		
	}
	
	

}
