package com.product.application.day12.product;

import java.util.*;
import java.util.stream.Collectors;

// Convert List into Map

record EmployeeListMap(int id, String name, double salary) {
	
}

public class ConvertListToMap {

	public static void main(String[] args) {
		
		 List<EmployeeListMap> list = List.of(
	                new EmployeeListMap(101, "Rahul", 50000),
	                new EmployeeListMap(102, "Amit", 75000),
	                new EmployeeListMap(103, "Sneha", 65000)
	        );

	        Map<Integer, String> result = list.stream()
	                .collect(Collectors.toMap(
	                		EmployeeListMap::id,
	                		EmployeeListMap::name
	                ));

	        System.out.println(result);
	        
	}
}
