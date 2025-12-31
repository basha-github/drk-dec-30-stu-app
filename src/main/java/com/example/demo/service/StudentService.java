package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Student;
import com.example.demo.repo.StudentRepo;



@Service
public class StudentService {
	
	@Autowired
	StudentRepo stuRepo;

	public void saveStudent(Student stuData) {
		
		stuRepo.save(stuData);
		
	}

	public void pushData() {
		String[] firstnames= {"Basha","John","Abdul","Umar","Ramu",
				"Shasi","Devi","Jyothi","Kiran","Akhila",
				"Anirudh","Vamshi","Kishore","Nikhil","Ganesh"};
		
		String[] lastNames = {"Peddi","Meka","Maganti","Shaik","Syed",
				"Alur","Kollur","Akula","Gaddam","Siri",
				"Reddy","Naidu","Choudary","Mudiraj","Goud"};
	
		List<Student> stuList = new ArrayList<Student>();
		
		for(int i=1;i<=100000;i++) {
			Student s1= new Student(
					getRandomNo(1000,100000000),
					firstnames[getRandomNo(0,14)]+" "
					+lastNames[getRandomNo(0,14)]
							, "DRK", "CSE", 
					getRandomNo(15000,45000), 
					getRandomNo(60,95),
					getRandomNo(20,85),
					getRandomNo(10,75));
			
			
			stuList.add(s1);
		}
		
		stuRepo.saveAll(stuList);
		
	}

	
	int getRandomNo(int min,int max) {
		
		 int randomNum = min + (int)(Math.random() * ((max - min) + 1));
		 
		return randomNum;
	}
}
