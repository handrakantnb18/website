package com.product.application.day14.product;

import java.util.*;
import java.util.stream.Collectors;

// Find Average Salary Department-wise

record EmployeeAverage(int id, String name,
        String department, double salary) {
	
}

public class AvaregeSalaryDept {

	public static void main(String[] args) {
		
		 List<EmployeeAverage> list = List.of(
	                new EmployeeAverage(101, "Rahul", "IT", 50000),
	                new EmployeeAverage(102, "Amit", "IT", 70000),
	                new EmployeeAverage(103, "Sneha", "HR", 60000),
	                new EmployeeAverage(104, "Priya", "HR", 80000)
	        );

	        Map<String, Double> result = list.stream()
	                .collect(Collectors.groupingBy(
	                		EmployeeAverage::department,
	                        Collectors.averagingDouble(EmployeeAverage::salary)
	                ));

	        System.out.println(result);
	        
	}
}
