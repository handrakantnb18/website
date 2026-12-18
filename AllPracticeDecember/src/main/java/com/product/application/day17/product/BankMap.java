package com.product.application.day17.product;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import com.product.application.day12.product.Bank;


public class BankMap {

	public static void main(String[] args) {

		Map<Integer, Bank> map = new HashMap<>();

		map.put(101, new Bank(101, "SBI", "Rahul", "rahul@gmail.com", 50000.0, "Kothrud", "Pune", "Savings",
				12345678901L, "SBIN0001001"));

		map.put(102, new Bank(102, "HDFC", "Amit", "amit@gmail.com", 75000.0, "Andheri", "Mumbai", "Current",
				12345678902L, "HDFC0001002"));

		map.put(103, new Bank(103, "ICICI", "Sneha", "sneha@gmail.com", 65000.0, "FC Road", "Pune", "Savings",
				12345678903L, "ICIC0001003"));

		map.put(104, new Bank(104, "Axis", "Priya", "priya@gmail.com", 90000.0, "Baner", "Pune", "Current",
				12345678904L, "UTIB0001004"));

		map.put(105, new Bank(105, "Kotak", "Vijay", "vijay@gmail.com", 40000.0, "Thane", "Mumbai", "Savings",
				12345678905L, "KKBK0001005"));

		map.put(106, new Bank(106, "PNB", "Neha", "neha@gmail.com", 85000.0, "Camp", "Pune", "Savings", 12345678906L,
				"PUNB0001006"));

		map.put(107, new Bank(107, "BOB", "Kiran", "kiran@gmail.com", 30000.0, "Nashik Road", "Nashik", "Current",
				12345678907L, "BARB0001007"));

		map.put(108, new Bank(108, "Canara", "Rohit", "rohit@gmail.com", 95000.0, "Shivaji Nagar", "Pune", "Savings",
				12345678908L, "CNRB0001008"));

		map.put(109, new Bank(109, "Union Bank", "Pooja", "pooja@gmail.com", 55000.0, "Dadar", "Mumbai", "Current",
				12345678909L, "UBIN0001009"));

		map.put(110, new Bank(110, "IDBI", "Akash", "akash@gmail.com", 80000.0, "Nashik", "Nashik", "Savings",
				12345678910L, "IBKL0001010"));

		// Display all Bank objects

//		for (Map.Entry<Integer, Bank> entry : map.entrySet()) {
//
//			System.out.println("Key : " + entry.getKey());
//			System.out.println("Bank Details : " + entry.getValue());
//			System.out.println("--------------------------------");
//		}

		
		// Find Bank with Highest Balance

//		Bank highestBank = map.values().stream()
//				.max((b1, b2) -> Double.compare
//						(b1.getBalance(), b2.getBalance()))
//				.orElse(null);
//
//		System.out.println("Bank with Highest Balance:");
//
//		if (highestBank != null) {
//			System.out.println("Bank ID : " + highestBank.getBid());
//			System.out.println("Bank Name : " + highestBank.getBankName());
//			System.out.println("Account Holder : " + highestBank.getAccountHolderName());
//			System.out.println("Balance : " + highestBank.getBalance());
//			System.out.println("City : " + highestBank.getCity());
//		}

		// Find Bank with Lowest Balance

//		Bank lowestBank = map.values()
//		        .stream()
//		        .min((b1, b2) ->
//		                Double.compare(b1.getBalance(), b2.getBalance()))
//		        .orElse(null);
//
//		System.out.println("Bank with Lowest Balance:");
//
//		if (lowestBank != null) {
//		    System.out.println("Bank ID : " + lowestBank.getBid());
//		    System.out.println("Bank Name : " + lowestBank.getBankName());
//		    System.out.println("Account Holder : " + lowestBank.getAccountHolderName());
//		    System.out.println("Balance : " + lowestBank.getBalance());
//		    System.out.println("City : " + lowestBank.getCity());
//		}

		// Find the Second-Highest Bank Balance
		
//		Optional<Double> secondHighestBalance = map.values()
//				.stream()
//				.map(Bank::getBalance)
//				.distinct()
//				.sorted(Comparator.reverseOrder())
//				.skip(1)
//				.findFirst();
//
//		System.out.println("Second Highest Bank Balance:");
//
//		secondHighestBalance.ifPresent(System.out::println);
		
		// Find Average Bank Balance City-wise

				Map<String, Double> averageBalance = map.values()
				        .stream()
				        .collect(Collectors.groupingBy(
				                Bank::getCity,
				                Collectors.averagingDouble(Bank::getBalance)
				        ));

				System.out.println("Average Bank Balance City-wise:");

				averageBalance.forEach((city, average) -> {
				    System.out.println(city + " : " + average);
				});

		
	}
}
