package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Student {
	
	@Id
	private int stuid;
	private String name;
	private String college;
	private String course;
	private int fee;
	private int osMarks;
	private int cnMarks;
	private int cLangMarks;
	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Student(int stuid, String name, String college, String course, int fee, int osMarks, int cnMarks,
			int cLangMarks) {
		super();
		this.stuid = stuid;
		this.name = name;
		this.college = college;
		this.course = course;
		this.fee = fee;
		this.osMarks = osMarks;
		this.cnMarks = cnMarks;
		this.cLangMarks = cLangMarks;
	}
	public int getStuid() {
		return stuid;
	}
	public void setStuid(int stuid) {
		this.stuid = stuid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getCollege() {
		return college;
	}
	public void setCollege(String college) {
		this.college = college;
	}
	public String getCourse() {
		return course;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	public int getFee() {
		return fee;
	}
	public void setFee(int fee) {
		this.fee = fee;
	}
	public int getOsMarks() {
		return osMarks;
	}
	public void setOsMarks(int osMarks) {
		this.osMarks = osMarks;
	}
	public int getCnMarks() {
		return cnMarks;
	}
	public void setCnMarks(int cnMarks) {
		this.cnMarks = cnMarks;
	}
	public int getcLangMarks() {
		return cLangMarks;
	}
	public void setcLangMarks(int cLangMarks) {
		this.cLangMarks = cLangMarks;
	}
	
	
	
	
	
	

}
