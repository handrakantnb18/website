package com.product.application.day19.product;

//Create Employee using Record

record EmployeeOne(int id, String name, double salary) {
	
}

public class MainEmployee {

	public static void main(String[] args) {
		
		EmployeeOne emp = new EmployeeOne(101, "Rahul", 75000);

        System.out.println(emp.id());
        System.out.println(emp.name());
        System.out.println(emp.salary());
		
	}
}
