package com.day25.java;

import java.util.Comparator;

// custom sorting logic to sort movies first by rating and then by name.

class MovieComparator {

	private String name;

	private double rating;

	private int year;

	public MovieComparator(String name, double rating, int year) {
		this.name = name;
		this.rating = rating;
		this.year = year;
	}

	public String getN() {
		return name;
	}

	public double getR() {
		return rating;
	}

	public int getY() {
		return year;
	}

}

class Rating implements Comparator<MovieComparator> {
	public int compare(MovieComparator m1, MovieComparator m2) {

		return Double.compare(m2.getR(), m1.getR());
	}
}

class NameCompare implements Comparator<MovieComparator> {
	public int compare(MovieComparator m1, MovieComparator m2) {

		return m1.getN().compareTo(m2.getN());
	}
}
