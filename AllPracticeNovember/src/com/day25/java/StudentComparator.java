package com.day25.java;

import java.util.Comparator;

public class StudentComparator {

	int rollno;
	String name;
	int age;

	StudentComparator(int rollno, String name, int age) {
		this.rollno = rollno;
		this.name = name;
		this.age = age;
	}
}

class AgeComparator implements Comparator<StudentComparator> {
	public int compare(StudentComparator s1, StudentComparator s2) {
		if (s1.age == s2.age)
			return 0;
		else if (s1.age > s2.age)
			return 1;
		else
			return -1;
	}

}

class NameComparator implements Comparator<StudentComparator> {
	public int compare(StudentComparator s1, StudentComparator s2) {
		return s1.name.compareTo(s2.name);
	}
}
