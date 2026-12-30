package com.product.application.day29.product;

// Student class – Common model

public class Student {

	private Integer id;
	
	private String name;
	
	private String email;
	
	private Double marks;
	
	private String course;
	
	private String city;
	
	private String college;
	
	private String gender;

	public Student(Integer id, String name, String email, Double marks, 
			String course, String city, String college,
			String gender) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.marks = marks;
		this.course = course;
		this.city = city;
		this.college = college;
		this.gender = gender;
	}

	// Student class – Common model Student

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Double getMarks() {
		return marks;
	}

	public void setMarks(Double marks) {
		this.marks = marks;
	}

	public String getCourse() {
		return course;
	}

	public void setCourse(String course) {
		this.course = course;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getCollege() {
		return college;
	}

	public void setCollege(String college) {
		this.college = college;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", email=" + email + ", marks=" + marks + ", course=" + course
				+ ", city=" + city + ", college=" + college + ", gender=" + gender + "]";
	}
	
	
	

}
