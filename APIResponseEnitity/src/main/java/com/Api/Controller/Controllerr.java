package com.Api.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.Api.entity.Share;

@RestController
@RequestMapping("/share")
public class Controllerr {
	
	@Autowired
	private com.Api.DAO.ShareDao ShareDao;

	
	@GetMapping("/Share")
	public ResponseEntity<List<Share>> getAllShare() {
		System.out.println("helllllllllooooooooooo");
		List<Share> getShare = ShareDao.GetShare();
		return ResponseEntity.ok().body(getShare);

	}
	
	@GetMapping("/GetShare/{sid}")
	public ResponseEntity<?> GetSingleShare(@PathVariable("sid") int sid) {

		Share sharebyid = ShareDao.getSharebyid(sid);

		return new ResponseEntity(sharebyid, HttpStatus.ACCEPTED);

	}


	
}
