package com.Api.Controller.advice;

import java.util.NoSuchElementException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class AdviceControoler {

	@ExceptionHandler(NoSuchElementException.class)
	public ResponseEntity<String> NoSuchElement(NoSuchElementException NoSuchElement) {
		System.out.println("hello");

		/*
		 * return new ResponseEntity<String>("id is not present in list" , //
		 * HttpStatus.BAD_REQUEST);
		 */

		return ResponseEntity.ok().body("id is not present");

	}

	@ExceptionHandler(Exception.class)
	public String excep(Exception exp) {
		return "something went wrong please check";
	}

}
