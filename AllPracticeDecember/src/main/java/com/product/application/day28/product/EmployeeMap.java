package com.product.application.day28.product;

import java.util.*;
import java.util.stream.Collectors;

public class EmployeeMap {

	public static void main(String[] args) {

		Map<Integer, Employee> map = new HashMap<>();

		map.put(1, new Employee(1, "Rahul", "rahul@gmail.com", 70000.0, "Permanent", "Pune", "Banking", "IT"));

		map.put(2, new Employee(2, "Amit", "amit@gmail.com", 50000.0, "Contract", "Mumbai", "Insurance", "HR"));

		map.put(3, new Employee(3, "Sneha", "sneha@gmail.com", 90000.0, "Permanent", "Pune", "Banking", "IT"));

		map.put(4,
				new Employee(4, "Priya", "priya@gmail.com", 60000.0, "Permanent", "Bangalore", "Finance", "Finance"));

		map.put(5, new Employee(5, "Vijay", "vijay@gmail.com", 40000.0, "Contract", "Mumbai", "Insurance", "HR"));

		map.put(6, new Employee(6, "Neha", "neha@gmail.com", 80000.0, "Permanent", "Pune", "Finance", "IT"));

		map.put(7, new Employee(7, "Kiran", "kiran@gmail.com", 55000.0, "Contract", "Bangalore", "Banking", "Finance"));

		map.put(8, new Employee(8, "Pooja", "pooja@gmail.com", 95000.0, "Permanent", "Mumbai", "Banking", "IT"));

		map.put(9, new Employee(9, "Sachin", "sachin@gmail.com", 45000.0, "Contract", "Pune", "Insurance", "HR"));

		map.put(10, new Employee(10, "Anita", "anita@gmail.com", 75000.0, "Permanent", "Bangalore", "Finance", "IT"));

		// Find employees earning salary greater than 50,000
		
//		map.values().stream()
//	    .filter(e -> e.getSalary() > 50000)
//	    .forEach(e -> System.out.println(
//	        e.getName() + " : " + e.getSalary()
//	    ));

		// Find the employee with the highest salary
		
//		Optional<Employee> highest = map.values().stream()
//			    .max(Comparator.comparingDouble(Employee::getSalary));
//
//			highest.ifPresent(e ->
//			    System.out.println(e.getName() + " : " + e.getSalary())
//			);
			
		// Find the second-highest salary
		
//		Optional<Employee> secondHighest = map.values().stream()
//			    .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
//			    .skip(1)
//			    .findFirst();
//
//			secondHighest.ifPresent(e ->
//			    System.out.println(e.getName() + " : " + e.getSalary())
//			);

		// Sort employees by salary ascending
		
//		map.values().stream()
//	    .sorted(Comparator.comparingDouble(Employee::getSalary))
//	    .forEach(e ->
//	        System.out.println(e.getName() + " : " + e.getSalary())
//	    );
//		
		// Find average salary city-wise
		
		Map<String, Double> result = map.values().stream()
			    .collect(Collectors.groupingBy(
			        Employee::getCity,
			        Collectors.averagingDouble(Employee::getSalary)
			    ));

			result.forEach((city, average) ->
			    System.out.println(city + " : " + average)
			);

		// Count employees department-wise
		
//		Map<String, Long> result = map.values().stream()
//			    .collect(Collectors.groupingBy(
//			        Employee::getDepartment,
//			        Collectors.counting()
//			    ));
//
//			result.forEach((department, count) ->
//			    System.out.println(department + " : " + count)
//			);

		// Find employees working in Pune
		
//		map.values().stream()
//	    .filter(e -> e.getCity().equalsIgnoreCase("Pune"))
//	    .forEach(e -> System.out.println(e.getName()));
//		
//		Map<String, Optional<Employee>> result =
//			    map.values().stream()
//			        .collect(Collectors.groupingBy(
//			            Employee::getDepartment,
//			            Collectors.maxBy(
//			                Comparator.comparingDouble(Employee::getSalary)
//			            )
//			        ));
//
//			result.forEach((department, employee) ->
//			    employee.ifPresent(e ->
//			        System.out.println(
//			            department + " : " + e.getName() + " : " + e.getSalary()
//			        )
//			    )
//			);
		
		// 
	
	}
}
