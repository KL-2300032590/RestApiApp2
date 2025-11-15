package com.practice.rest;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.practice.model.Student;

@RestController
@RequestMapping("api")
public class StudentController
{	
	
	@GetMapping("/info")
	public ResponseEntity<Student> studentInfo()
	{
		Student s = new Student(1,"Pardhu","Benguluru");
		return new ResponseEntity<Student>(s,HttpStatus.OK);
	}
	
	@PostMapping("/add")
	public String studentInfo2(@RequestBody Student data)
	{
		System.out.println(data);
		return "added successfully";
	}

}
