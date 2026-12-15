package com.product.application.day12.product;

import java.util.*;
import java.util.stream.Collectors;

// Group Employees by Department

record Employee(int id, String name, String department) {
	
}
public class GroupEmployee {

	public static void main(String[] args) {
		
		 List<Employee> list = List.of(
	                new Employee(101, "Rahul", "IT"),
	                new Employee(102, "Amit", "HR"),
	                new Employee(103, "Sneha", "IT"),
	                new Employee(104, "Priya", "HR")
	        );

	        Map<String, List<Employee>> result = list.stream()
	                .collect(Collectors.groupingBy(
	                        Employee::department));

	        result.forEach((dept, employees) ->
	                System.out.println(dept + " : " + employees));
	        
	}
}
