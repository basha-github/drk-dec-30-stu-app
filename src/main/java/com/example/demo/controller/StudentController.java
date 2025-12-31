package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Student;
import com.example.demo.repo.StudentRepo;
import com.example.demo.service.StudentService;



@RestController
@CrossOrigin("*")
public class StudentController {
	
	
	@Autowired
	StudentService stuService;
	
	@Autowired
	StudentRepo stuRepo;
	
	
	@PostMapping("/drk/exam/stu/save")
	public String addNewStudent(@RequestBody Student stuData) {
		
		
		stuService.saveStudent(stuData);
		
		
		return "successfully added new student";
	}
	
	@PostMapping("/drk/exam/stu/generate")
	public String generateDB() {
		
		
		stuService.pushData();
		
		
		return "successfully generated db data";
	}
	
	
	
	

}
