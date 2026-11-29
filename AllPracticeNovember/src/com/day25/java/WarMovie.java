package com.day25.java;

import java.util.ArrayList;
import java.util.Collections;

// Comparable is an interface in java used to define the natural ordering of objects

public class WarMovie {

	public static void main(String[] args) {
		
		ArrayList<MovieWar> list = new ArrayList<MovieWar>();
		
		list.add(new MovieWar("Star Wars", 8.8, 1980));
		list.add(new MovieWar("Empire Strikes Back", 8.9, 1978));
		list.add(new MovieWar("Return of the Jedi", 8.4, 1983));
		
		Collections.sort(list);
		
		System.out.println("Movies after sorting by years : ");
		
		for (MovieWar m : list) {
			System.out.println(m.getName() +" " + m.getRating()+" "+ m.getYear());
			
		}
	}
}
