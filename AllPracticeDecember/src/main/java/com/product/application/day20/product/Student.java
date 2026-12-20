package com.product.application.day20.product;

// A Student class can contain 10 variables

public class Student {

	private Integer sid;

	private String name;

	private String email;

	private Double marks;

	private String course;

	private String city;

	private String gender;

	private Integer age;

	private String college;

	private String department;

	
	@Override
	public String toString() {
		return "Student [sid=" + sid + ", name=" + name + ", email=" + email + ", marks=" + marks + ", course=" + course
				+ ", city=" + city + ", gender=" + gender + ", age=" + age + ", college=" + college + ", department="
				+ department + "]";
	}

	// 10 variables to store student information such as ID, name, email, marks, course, and city.
	
	public Integer getSid() {
		return sid;
	}


	public void setSid(Integer sid) {
		this.sid = sid;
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


	public String getGender() {
		return gender;
	}


	public void setGender(String gender) {
		this.gender = gender;
	}


	public Integer getAge() {
		return age;
	}


	public void setAge(Integer age) {
		this.age = age;
	}


	public String getCollege() {
		return college;
	}


	public void setCollege(String college) {
		this.college = college;
	}


	public String getDepartment() {
		return department;
	}


	public void setDepartment(String department) {
		this.department = department;
	}


	public Student(Integer sid, String name, String email, Double marks, String course, String city, String gender,
			Integer age, String college, String department) {
		super();
		this.sid = sid;
		this.name = name;
		this.email = email;
		this.marks = marks;
		this.course = course;
		this.city = city;
		this.gender = gender;
		this.age = age;
		this.college = college;
		this.department = department;
	}
	
	
}
