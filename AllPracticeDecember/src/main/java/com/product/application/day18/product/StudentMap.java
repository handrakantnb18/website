package com.product.application.day18.product;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import com.product.application.day15.product.Student;

public class StudentMap {

	public static void main(String[] args) {

		Map<Integer, Student> map = new HashMap<>();

		map.put(101, new Student(101, "Rahul", "rahul@gmail.com", 85.5, "Java", "Pune", "Male", 22, "Pune University",
				"Computer"));

		map.put(102, new Student(102, "Amit", "amit@gmail.com", 90.0, "Python", "Mumbai", "Male", 23,
				"Mumbai University", "IT"));

		map.put(103, new Student(103, "Sneha", "sneha@gmail.com", 95.5, "Java", "Pune", "Female", 21, "Pune University",
				"Computer"));

		map.put(104, new Student(104, "Priya", "priya@gmail.com", 78.0, "Python", "Nashik", "Female", 22,
				"Nashik University", "IT"));

		map.put(105, new Student(105, "Vijay", "vijay@gmail.com", 88.5, "Java", "Sangli", "Male", 24,
				"Shivaji University", "Computer"));

		map.put(106, new Student(106, "Neha", "neha@gmail.com", 92.0, "React", "Mumbai", "Female", 22,
				"Mumbai University", "IT"));

		map.put(107, new Student(107, "Kiran", "kiran@gmail.com", 65.5, "Java", "Pune", "Male", 23, "Pune University",
				"Computer"));

		map.put(108, new Student(108, "Pooja", "pooja@gmail.com", 82.0, "Python", "Kolhapur", "Female", 21,
				"Shivaji University", "IT"));

		map.put(109, new Student(109, "Sagar", "sagar@gmail.com", 75.5, "React", "Sangli", "Male", 22,
				"Shivaji University", "Computer"));

		map.put(110, new Student(110, "Anjali", "anjali@gmail.com", 98.0, "Java", "Mumbai", "Female", 23,
				"Mumbai University", "IT"));

		// Display all students

//		for (Map.Entry<Integer, Student> entry : map.entrySet()) {
//			System.out.println(entry.getKey() + " = " + entry.getValue());
//		}

		// Find the Student with the Highest Marks Using Java 8 Streams

//		Optional<Student> highestStudent = map.values()
//				.stream()
//				.max(Comparator.comparing(Student::getMarks));
//
//		highestStudent.ifPresent(student -> 
//		System.out.println("Highest Marks Student: " + student));

		
		// Find the Student with the Lowest Marks Using Java 8 Streams

//		Optional<Student> lowestStudent = map.values()
//                .stream()
//                .min(Comparator.comparing(Student::getMarks));
//
//        lowestStudent.ifPresent(student ->
//                System.out.println("Lowest Marks Student: " + student));

		// Find the Second-Highest Marks Using Java 8 Streams

//		 Optional<Double> secondHighest = map.values()
//	                .stream()
//	                .map(Student::getMarks)
//	                .distinct()
//	                .sorted(Comparator.reverseOrder())
//	                .skip(1)
//	                .findFirst();
//
//	        System.out.println("Second Highest Marks: "
//	                + secondHighest.orElse(null));

		// Sort students by marks ascending

//		map.values()
//		.stream()
//		.sorted(Comparator.comparing(Student::getMarks))
//				.forEach(student -> 
//				System.out.println(student.getName() +
//						" = " + student.getMarks()));

		// Sort students by marks Descending

//		map.values()
//		.stream()
//		.sorted(Comparator.comparing(Student::getMarks).reversed())
//				.forEach(student -> 
//				System.out.println(student.getName() + 
//						" = " + student.getMarks()));
//		

		
		// Find students whose marks are greater than 85

//		map.values()
//		.stream()
//		.filter(student -> student.getMarks() > 85)
//				.forEach(student -> 
//				System.out.println(student.getName() 
//						+ " = " + student.getMarks()));

		// Find duplicate student names

				List<String> duplicate = map.values()
						.stream()
						.collect(Collectors.groupingBy
								(Student::getName, 
										Collectors.counting()))
						.entrySet()
						.stream()
						.filter(entry -> entry.getValue() > 1)
						.map(Map.Entry::getKey)
						.collect(Collectors.toList());

				System.out.println(duplicate);

				
		
	}
}
