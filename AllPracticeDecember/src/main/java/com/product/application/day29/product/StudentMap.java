package com.product.application.day29.product;

import java.util.*;
import java.util.stream.Collectors;

public class StudentMap {

	public static void main(String[] args) {

		Map<Integer, Student> students = new HashMap<>();

		students.put(1, new Student(1, "Rahul", "rahul@gmail.com", 85.0, "Java", "Pune", "ABC College", "Male"));

		students.put(2, new Student(2, "Amit", "amit@gmail.com", 65.0, "Python", "Mumbai", "XYZ College", "Male"));

		students.put(3, new Student(3, "Sneha", "sneha@gmail.com", 95.0, "Java", "Pune", "ABC College", "Female"));

		students.put(4, new Student(4, "Priya", "priya@gmail.com", 75.0, "Python", "Mumbai", "XYZ College", "Female"));

		students.put(5, new Student(5, "Vijay", "vijay@gmail.com", 55.0, "Java", "Pune", "ABC College", "Male"));

		students.put(6,
				new Student(6, "Neha", "neha@gmail.com", 90.0, "Angular", "Bangalore", "PQR College", "Female"));

		students.put(7, new Student(7, "Kiran", "kiran@gmail.com", 80.0, "Java", "Mumbai", "XYZ College", "Male"));

		students.put(8,
				new Student(8, "Pooja", "pooja@gmail.com", 70.0, "Angular", "Bangalore", "PQR College", "Female"));

		students.put(9, new Student(9, "Sachin", "sachin@gmail.com", 88.0, "Python", "Pune", "ABC College", "Male"));

		students.put(10,
				new Student(10, "Anita", "anita@gmail.com", 60.0, "Java", "Bangalore", "PQR College", "Female"));

	
		// Find the student with highest marks
		
//		Optional<Student> result = students.values().stream()
//			    .max(Comparator.comparingDouble(Student::getMarks));
//
//			result.ifPresent(s ->
//			    System.out.println(s.getName() + " : " + s.getMarks())
//			);

		// Find the second-highest marks
		
//		Optional<Double> result = students.values().stream()
//			    .map(Student::getMarks)
//			    .distinct()
//			    .sorted(Comparator.reverseOrder())
//			    .skip(1)
//			    .findFirst();
//
//			System.out.println(result.orElse(0.0));

		// Find students scoring greater than 75
		
//		students.values().stream()
//	    .filter(s -> s.getMarks() > 75)
//	    .forEach(s ->
//	        System.out.println(s.getName() + " : " + s.getMarks())
//	    );
//		
		// Find average marks city-wise
		
		Map<String, Double> result = students.values().stream()
			    .collect(Collectors.groupingBy(
			        Student::getCity,
			        Collectors.averagingDouble(Student::getMarks)
			    ));

			result.forEach((city, avg) ->
			    System.out.println(city + " : " + avg)
			);

		// Group students by course
		
//		Map<String, List<Student>> result =
//			    students.values().stream()
//			        .collect(Collectors.groupingBy(Student::getCourse));
//
//			result.forEach((course, list) -> {
//			    System.out.println("Course: " + course);
//
//			    list.forEach(s ->
//			        System.out.println(s.getName())
//			    );
//			});

		// Count students gender-wise
		
//		Map<String, Long> result = students.values().stream()
//			    .collect(Collectors.groupingBy(
//			        Student::getGender,
//			        Collectors.counting()
//			    ));
//
//			result.forEach((gender, count) ->
//			    System.out.println(gender + " : " + count)
//			);
		
		
	}
}
