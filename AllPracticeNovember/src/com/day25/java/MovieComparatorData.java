package com.day25.java;

import java.util.ArrayList;
import java.util.Collections;

// It defines external or custom sorting logic, Custom order sorting
// It is used for multiple sorting orders, compare()

public class MovieComparatorData {

	public static void main(String[] args) {

		ArrayList<MovieComparator> m = new ArrayList<>();
		m.add(new MovieComparator("Force Awakens", 8.3, 2015));
		m.add(new MovieComparator("Star Wars", 8.7, 1977));
		m.add(new MovieComparator("Empire Strikes Back", 8.8, 1980));
		m.add(new MovieComparator("Force Awakens", 8.1, 2019));
		m.add(new MovieComparator("Star Wars", 8.0, 1978));
		m.add(new MovieComparator("Empire Strikes Back", 9.1, 1990));

		Collections.sort(m, new Rating());

		System.out.println("Movies sorted by rating:");
		for (MovieComparator m1 : m) {
			System.out.println(m1.getR() + " " + m1.getN() + " " + m1.getY());
		}

		Collections.sort(m, new NameCompare());

		System.out.println("\nMovies sorted by name:");
		for (MovieComparator m1 : m) {
			System.out.println(m1.getN() + " " + m1.getR() + " " + m1.getY());
		}

	}
}
