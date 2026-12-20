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
	
	
	
}
