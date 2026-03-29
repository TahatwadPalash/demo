package com.log4j.Controller;

import org.apache.log4j.BasicConfigurator;
import org.apache.log4j.Logger;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController("/")
public class MainController {

	static Logger log = Logger.getLogger(MainController.class);
	
	/*
	 * { BasicConfigurator.configure(); }
	 */
	// @RequestMapping(value="/",method = RequestMethod.GET)

	@ResponseBody
	@GetMapping("/view")
	public String method() {

		System.out.println("helllllllll");
		log.debug("Hello this is a debug message");
		log.info("Hello this is an info message");

		return "index in my page";

	}

}
