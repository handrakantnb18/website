package com.product.application.day14.product;

// Find Employee Salary using Record

record MainEmployeeTwo(int id, String name, double salary) {
	
}

public class EmployeeTwo {

	public static void main(String[] args) {
		
		MainEmployeeTwo emp = new MainEmployeeTwo(1,  "Pooja", 55000.00);
		
		if (emp.salary() > 50000) {
            System.out.println("High Salary Employee");
        } else {
            System.out.println("Low Salary Employee");
        }
		
	}
}
