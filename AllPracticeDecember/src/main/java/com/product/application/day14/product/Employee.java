package com.product.application.day14.product;
// Create Employee using Record

record MainEmployee(int id, String name, double salary) {

}

public class Employee {

	public static void main(String[] args) {

		MainEmployee emp = new MainEmployee(101, "Priyanka", 850000);
		MainEmployee emp1 = new MainEmployee(102, "Amit", 750000);
		MainEmployee emp2 = new MainEmployee(103, "Chandrakant", 950000);
		
		System.out.println("=================");
		System.out.println(emp.id());
		System.out.println(emp.name());
		System.out.println(emp.salary());
	
		System.out.println("=================");
		System.out.println(emp1.id());
		System.out.println(emp1.name());
		System.out.println(emp1.salary());
	
		System.out.println("=================");
		System.out.println(emp2.id());
		System.out.println(emp2.name());
		System.out.println(emp2.salary());
		System.out.println("=================");
		
	}
}
