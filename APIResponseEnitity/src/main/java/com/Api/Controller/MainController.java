package com.Api.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.Api.entity.Share;

@RestController
public class MainController {

	@Autowired
	private com.Api.DAO.ShareDao ShareDao;

	@GetMapping("/")
	public ResponseEntity<String> test() {

		HttpHeaders header = new HttpHeaders();
		header.add("token", "token value");

		return ResponseEntity.ok().headers(header).body("testingggggggg");

	}

	@GetMapping("/Share")
	public ResponseEntity<List<Share>> getAllShare() {
		List<Share> getShare = ShareDao.GetShare();
		return ResponseEntity.ok().body(getShare);

	}

	@PostMapping("/AddShare")
	public ResponseEntity<Share> SaveShare(@RequestBody Share share) {

		Share addShare = ShareDao.AddShare(share);
		return ResponseEntity.ok().body(addShare);

	}

	@GetMapping("/GetShare/{sid}")
	public ResponseEntity<?> GetSingleShare(@PathVariable("sid") int sid) {

		Share sharebyid = ShareDao.getSharebyid(sid);

		return new ResponseEntity(sharebyid, HttpStatus.ACCEPTED);

	}

	@PutMapping("/updateshare")
	public ResponseEntity<?> updateShare(@RequestBody Share share) {
		Share updateShare = ShareDao.UpdateShare(share);
		HttpHeaders header = new HttpHeaders();

		header.add("update", "share");

		return ResponseEntity.ok().headers(header).body(updateShare);
	}

	@PatchMapping("/update/{id}")
	public ResponseEntity<Share> Shareupdate(@PathVariable int id, @RequestBody Share share) {
		System.out.println("Patch 1111111111");
		Share updateSharepatch = ShareDao.UpdateSharepatch(id, share);
		System.out.println("Patch 222222");
		return ResponseEntity.ok().body(updateSharepatch);
	}

}
