package com.product.application.day7.product;

public class Student {

	private Integer sid;
	
    private String name;
    
    private String email;
    
    private Double marks;
    
    private String city;
    
    private String state;
    
    private String gender;
    
    private Integer age;
    
    private String course;
    
    private String college;
    
	@Override
	public String toString() {
		return "Student [sid=" + sid + ", name=" + name + ", email=" + email + ", marks=" + marks + ", city=" + city
				+ ", state=" + state + ", gender=" + gender + ", age=" + age + ", course=" + course + ", college="
				+ college + "]";
	}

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

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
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

	public String getCourse() {
		return course;
	}

	public void setCourse(String course) {
		this.course = course;
	}

	public String getCollege() {
		return college;
	}

	public void setCollege(String college) {
		this.college = college;
	}

	public Student(Integer sid, String name, String email, Double marks, String city, String state, String gender,
			Integer age, String course, String college) {
		super();
		this.sid = sid;
		this.name = name;
		this.email = email;
		this.marks = marks;
		this.city = city;
		this.state = state;
		this.gender = gender;
		this.age = age;
		this.course = course;
		this.college = college;
	}
    
    
    
    
}
