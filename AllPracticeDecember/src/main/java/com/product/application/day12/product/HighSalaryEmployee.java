package com.product.application.day12.product;

import java.util.*;

// Find Highest Salary Employee

record EmployeeSalary(int id, String name, double salary) {
	
}

public class HighSalaryEmployee {

	public static void main(String[] args) {
		
		List<EmployeeSalary> list = List.of(
                new EmployeeSalary(101, "Rahul", 50000),
                new EmployeeSalary(102, "Amit", 75000),
                new EmployeeSalary(103, "Sneha", 90000)
        );

		EmployeeSalary result = list.stream()
                .max(Comparator.comparing(EmployeeSalary::salary))
                .orElse(null);

        System.out.println(result);
        
	}
}
