package com.practice.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import com.practice.service.IGreetings;

@RestController
@RequestMapping("api")
public class GrettingController 
{
	
	@Autowired
	private IGreetings greets;
	
	@GetMapping("/greet")
	public ResponseEntity<String> getWishes()
	{
		String res = greets.generateWish("pardha");
		return new ResponseEntity<>(res,HttpStatus.OK);
	}
	
	
	
}
