package com.product.application.day5.product;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import com.product.application.day4.product.Product;

public class ProductCustomize {

	public static void main(String[] args) {
		
		Map<Integer, Product> map = new HashMap<>();

		map.put(101, new Product(101, "Laptop", "laptop@gmail.com", 55000.0, "Electronics", "Pune", "B1", 10));

		map.put(102, new Product(102, "Mobile", "mobile@gmail.com", 25000.0, "Electronics", "Mumbai", "B2", 20));

		map.put(103, new Product(103, "Keyboard", "keyboard@gmail.com", 1500.0, "Accessories", "Pune", "B1", 50));

		map.put(104, new Product(104, "Mouse", "mouse@gmail.com", 800.0, "Accessories", "Mumbai", "B2", 40));

		map.put(105, new Product(105, "Monitor", "monitor@gmail.com", 12000.0, "Electronics", "Pune", "B3", 15));

		map.put(106, new Product(106, "Chair", "chair@gmail.com", 5000.0, "Furniture", "Nashik", "B4", 25));

		map.put(107, new Product(107, "Table", "table@gmail.com", 8000.0, "Furniture", "Pune", "B3", 12));

		map.put(108, new Product(108, "Headphone", "headphone@gmail.com", 2000.0, "Accessories", "Mumbai", "B2", 30));

		map.put(109, new Product(109, "Printer", "printer@gmail.com", 15000.0, "Electronics", "Nashik", "B4", 8));

		map.put(110, new Product(110, "Bottle", "bottle@gmail.com", 500.0, "Home", "Pune", "B1", 100));

		// Create 10 Product objects using HashMap
		
		// map.forEach((k, v) -> System.out.println(v));

		
		// Find products with price greater than 10,000 using Java 8 Streams
		
//		 map.values().stream()
//        .filter(p -> p.getPrice() > 10000)
//        .forEach(p -> System.out.println(
//                p.getPname() + " - " + p.getPrice()
//        ));
	
		
 // Find the product with the highest price
		
//		Optional<Product> highestPrice = map.values()
//                .stream()
//                .max(Comparator.comparing(Product::getPrice));
//
//        highestPrice.ifPresent(p ->
//                System.out.println(
//                        p.getPname() + " - " + p.getPrice()
//                )
//        );
	
		
		// Find average product price city-wise
		
//		 Map<String, Double> averagePrice = map.values()
//	                .stream()
//	                .collect(Collectors.groupingBy(
//	                        Product::getCity,
//	                        Collectors.averagingDouble(Product::getPrice)
//	                ));
//
//	        averagePrice.forEach((city, avg) ->
//	                System.out.println(city + " = " + avg)
//	        );
	
	      // Find the second-highest product price
        
			 Optional<Double> secondHighest = map.values()
		                .stream()
		                .map(Product::getPrice)
		                .distinct()
		                .sorted(Comparator.reverseOrder())
		                .skip(1)
		                .findFirst();

		        secondHighest.ifPresent(price ->
		                System.out.println("Second Highest Price: " + price)
		        );

		
	}
}
