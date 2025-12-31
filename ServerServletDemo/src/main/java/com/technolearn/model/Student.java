package com.technolearn.model;

public class Student {
	public int id;
	public String fname;
	public String city;
	
	public Student() {}

	public Student(int id, String fname, String city) {
		
		this.id = id;
		this.fname = fname;
		this.city = city;
	}

	public Student(String fname, String city) {
		
		this.fname = fname;
		this.city = city;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getFname() {
		return fname;
	}

	public void setFname(String fname) {
		this.fname = fname;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}
	

}
