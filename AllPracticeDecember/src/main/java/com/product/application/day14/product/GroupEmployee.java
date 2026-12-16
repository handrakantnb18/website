package com.product.application.day14.product;

import java.util.*;
import java.util.stream.Collectors;

// Group Employees by Department

record EmployeeGroup(int id, String name, String department) {
	
}

public class GroupEmployee {

	public static void main(String[] args) {
		
		 List<EmployeeGroup> list = List.of(
	                new EmployeeGroup(101, "Rahul", "IT"),
	                new EmployeeGroup(102, "Amit", "HR"),
	                new EmployeeGroup(103, "Sneha", "IT"),
	                new EmployeeGroup(104, "Priya", "HR")
	        );

	        Map<String, List<EmployeeGroup>> result = list.stream()
	                .collect(Collectors.groupingBy(
	                		EmployeeGroup::department));

	        result.forEach((dept, employees) ->
	                System.out.println(dept + " : " + employees));
	        
	}
}
