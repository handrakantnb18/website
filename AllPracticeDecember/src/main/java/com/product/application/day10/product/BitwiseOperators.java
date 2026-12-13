package com.product.application.day10.product;

// Bitwise operators work faster than arithmetic operators used above

class Stud {
	
    public void decToBinary(int n)
    {
        for (int i = 31; i >= 0; i--) {
            int k = n >> i;
            if ((k & 1) > 0)
                System.out.print("1");
            else
                System.out.print("0");
        }
    }
}

public class BitwiseOperators {

	public static void main(String[] args) {

		Stud s = new Stud();
		int n = 32;
		System.out.println("Decimal - " + n);
		System.out.print("Binary - ");
		s.decToBinary(n);

	}
}
