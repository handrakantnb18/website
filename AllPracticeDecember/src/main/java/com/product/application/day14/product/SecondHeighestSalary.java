package com.product.application.day14.product;

import java.util.*;

// Find the Second-Highest Employee Salary

record EmployeeSecondHSalary(int id, String name, double salary) {

}

public class SecondHeighestSalary {

	public static void main(String[] args) {

		List<EmployeeSecondHSalary> employees = List.of(
				new EmployeeSecondHSalary(101, "Rahul", 50000),
				new EmployeeSecondHSalary(102, "Amit", 75000), 
				new EmployeeSecondHSalary(103, "Sneha", 90000),
				new EmployeeSecondHSalary(104, "Priya", 90000), 
				new EmployeeSecondHSalary(105, "Vijay", 40000));

		System.out.println(employees);
		
	}
}
