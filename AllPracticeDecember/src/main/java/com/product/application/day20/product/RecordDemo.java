package com.product.application.day20.product;

// Java 17 Record

public class RecordDemo {

	record Employee(Integer id, String name, Double salary) {
	}

	public static void main(String[] args) {

		Employee emp = new Employee
				(101, "Rahul", 75000.0);

		System.out.println(emp.id());
		System.out.println(emp.name());
		System.out.println(emp.salary());

	}
}
