package com.product.application.day7.product;

import java.util.*;
import java.util.stream.Collectors;

public class StudentMap {

	public static void main(String[] args) {

		Map<Integer, Student> map = new HashMap<>();

		map.put(101, new Student(101, "Rahul", "rahul@gmail.com", 85.5, "Pune", "Maharashtra", "Male", 22, "Java",
				"Pune University"));

		map.put(102, new Student(102, "Amit", "amit@gmail.com", 72.5, "Mumbai", "Maharashtra", "Male", 23, "Python",
				"Mumbai University"));

		map.put(103, new Student(103, "Sneha", "sneha@gmail.com", 92.0, "Pune", "Maharashtra", "Female", 21, "Java",
				"Pune University"));

		map.put(104, new Student(104, "Priya", "priya@gmail.com", 68.5, "Sangli", "Maharashtra", "Female", 22,
				"Testing", "Shivaji University"));

		map.put(105, new Student(105, "Vijay", "vijay@gmail.com", 88.0, "Kolhapur", "Maharashtra", "Male", 24, "Java",
				"Shivaji University"));

		map.put(106, new Student(106, "Neha", "neha@gmail.com", 76.5, "Mumbai", "Maharashtra", "Female", 21, "Python",
				"Mumbai University"));

		map.put(107, new Student(107, "Kiran", "kiran@gmail.com", 95.0, "Pune", "Maharashtra", "Male", 23, "Java",
				"Pune University"));

		map.put(108, new Student(108, "Pooja", "pooja@gmail.com", 81.5, "Nashik", "Maharashtra", "Female", 22,
				"Testing", "Nashik University"));

		map.put(109, new Student(109, "Akash", "akash@gmail.com", 64.0, "Sangli", "Maharashtra", "Male", 24, "Python",
				"Shivaji University"));

		map.put(110, new Student(110, "Anjali", "anjali@gmail.com", 89.5, "Kolhapur", "Maharashtra", "Female", 21,
				"Java", "Shivaji University"));

		// Display all students

//		for (Map.Entry<Integer, Student> entry : map.entrySet()) {
//
//			System.out.println(entry.getKey() + " = " + entry.getValue());
//		}

		// Create 10 Student objects using HashMap<Integer, Student>.

		//Find student with the highest marks.
		
//		 Student highestStudent = map.values()
//	                .stream()
//	                .max(Comparator.comparing(Student::getMarks))
//	                .orElse(null);
//
//	        System.out.println("Student with Highest Marks:");
//
//	        System.out.println(highestStudent);
	        
	        // Find the student with the lowest marks using Java 8 Streams.
		
//	        Student lowestStudent = map.values()
//	                .stream()
//	                .min(Comparator.comparing(Student::getMarks))
//	                .orElse(null);
//	        System.out.println(lowestStudent);
	        
		// Find the Second-Highest Marks using Java 8 Streams
		
//		Double secondHighestMarks = map.values()
//		        .stream()
//		        .map(Student::getMarks)
//		        .distinct()
//		        .sorted(Comparator.reverseOrder())
//		        .skip(1)
//		        .findFirst()
//		        .orElse(null);
//
//		System.out.println("Second Highest Marks: " + secondHighestMarks);    
		
		  // Find second-highest marks

//        Double secondHighestMarks = map.values()
//                .stream()
//                .map(Student::getMarks)
//                .distinct()
//                .sorted(Comparator.reverseOrder())
//                .skip(2)
//                .findFirst()
//                .orElse(null);
//
//        System.out.println("Second Highest Marks: " + secondHighestMarks);
        
        
        // Find students with marks greater than 75 using Java 8 Streams.
		
//        map.values()
//        .stream()
//        .filter(s -> s.getMarks() > 75)
//        .forEach(System.out::println);
        
		// Find Average Marks City-Wise using Java 8 Streams
		
//		Map<String, Double> averageMarks = map.values()
//		        .stream()
//		        .collect(Collectors.groupingBy(
//		                Student::getCity,
//		                Collectors.averagingDouble(Student::getMarks)
//		        ));
//
//		averageMarks.forEach((city, avg) ->
//		        System.out.println(city + " = " + avg));
		
		 // Average marks city-wise

//        Map<String, Double> averageMarks = map.values()
//                .stream()
//                .collect(Collectors.groupingBy(
//                        Student::getCity,
//                        Collectors.averagingDouble(Student::getMarks)
//                ));
//
//        averageMarks.forEach((city, avg) ->
//                System.out.println(city + " = " + avg));
        
        // Group Students by Course using Java 8 Streams
		
//        Map<String, List<Student>> groupedStudents = map.values()
//                .stream()
//                .collect(Collectors.groupingBy(Student::getCourse));
//
//        groupedStudents.forEach((course, students) -> {
//            System.out.println("Course: " + course);
//
//            students.forEach(s ->
//                    System.out.println(s.getName()));
//        });
        
        
        // Group students by course

        Map<String, List<Student>> groupedStudents = map.values()
                .stream()
                .collect(Collectors.groupingBy(Student::getCourse));
        
        System.out.println(groupedStudents);
        
     // Display grouped students

        groupedStudents.forEach((course, students) -> {

            System.out.println("\nCourse: " + course);

            students.forEach(s ->
                    System.out.println(s.getName()));
        });
        
        
        
        
	}
}
