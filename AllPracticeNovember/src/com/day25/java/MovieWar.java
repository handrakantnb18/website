package com.day25.java;

// Movie class implements Comparable interface to define default sorting

public class MovieWar implements Comparable<MovieWar> {

	private String name;
	
	private double rating;
	
	private int year;
	
	public MovieWar(String name, double rating, int year) {
		this.name = name;
		this.rating = rating;
		this.year = year;
		
	}
	
	public int compareTo(MovieWar m)
	{
		return this.year - m.year;
	}
	
	public String getName() {
        return name;
    }

    public double getRating() {
        return rating;
    }

    public int getYear() {
        return year;
    }
    
}
