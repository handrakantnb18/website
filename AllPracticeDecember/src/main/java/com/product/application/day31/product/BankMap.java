package com.product.application.day31.product;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import com.product.application.day30.product.Bank;

public class BankMap {

	public static void main(String[] args) {
		
		Map<Integer, Bank> banks = new HashMap<>();

		banks.put(1, new Bank(1, "Rahul", 70000.0, "SBI", "Pune", "Savings", "rahul@gmail.com", "SBIN001"));

		banks.put(2, new Bank(2, "Amit", 50000.0, "HDFC", "Mumbai", "Current", "amit@gmail.com", "HDFC001"));

		banks.put(3, new Bank(3, "Sneha", 90000.0, "ICICI", "Pune", "Savings", "sneha@gmail.com", "ICIC001"));

		banks.put(4, new Bank(4, "Priya", 60000.0, "SBI", "Mumbai", "Savings", "priya@gmail.com", "SBIN002"));

		banks.put(5, new Bank(5, "Vijay", 40000.0, "HDFC", "Pune", "Current", "vijay@gmail.com", "HDFC002"));

		banks.put(6, new Bank(6, "Neha", 80000.0, "ICICI", "Bangalore", "Savings", "neha@gmail.com", "ICIC002"));

		banks.put(7, new Bank(7, "Kiran", 55000.0, "SBI", "Bangalore", "Current", "kiran@gmail.com", "SBIN003"));

		banks.put(8, new Bank(8, "Pooja", 95000.0, "HDFC", "Mumbai", "Savings", "pooja@gmail.com", "HDFC003"));

		banks.put(9, new Bank(9, "Sachin", 45000.0, "ICICI", "Pune", "Current", "sachin@gmail.com", "ICIC003"));

		banks.put(10, new Bank(10, "Anita", 75000.0, "SBI", "Bangalore", "Savings", "anita@gmail.com", "SBIN004"));

		// Find the highest bank balance
		
//		Optional<Bank> result = banks.values().stream()
//			    .max(Comparator.comparingDouble(Bank::getBalance));
//
//			result.ifPresent(b ->
//			    System.out.println(b.getName() + " : " + b.getBalance())
//			);

// Find the second-highest bank balance
		
//		Optional<Double> result = banks.values().stream()
//			    .map(Bank::getBalance)
//			    .distinct()
//			    .sorted(Comparator.reverseOrder())
//			    .skip(1)
//			    .findFirst();
//
//			System.out.println("Second Highest Balance: " +
//			        result.orElse(0.0));

	// Find bank customers having balance greater than 50,000
		
//		banks.values().stream()
//	    .filter(b -> b.getBalance() > 50000)
//	    .forEach(b ->
//	        System.out.println(b.getName() + " : " + b.getBalance())
//	    );
	
	// Calculate average balance city-wise
		
//		Map<String, Double> result = banks.values().stream()
//			    .collect(Collectors.groupingBy(
//			        Bank::getCity,
//			        Collectors.averagingDouble(Bank::getBalance)
//			    ));
//
//			result.forEach((city, average) ->
//			    System.out.println(city + " : " + average)
//			);


	// Group customers by account type
		
//		Map<String, List<Bank>> result =
//			    banks.values().stream()
//			        .collect(Collectors.groupingBy(Bank::getAccountType));
//
//			result.forEach((type, list) -> {
//			    System.out.println("Account Type: " + type);
//
//			    list.forEach(b ->
//			        System.out.println(b.getName())
//			    );
//			});

		// Calculate total bank balance branch-wise
		
				Map<String, Double> result = banks.values().stream()
					    .collect(Collectors.groupingBy(
					        Bank::getBranch,
					        Collectors.summingDouble(Bank::getBalance)
					    ));

					result.forEach((branch, total) ->
					    System.out.println(branch + " : " + total)
					);
		
	}
}
