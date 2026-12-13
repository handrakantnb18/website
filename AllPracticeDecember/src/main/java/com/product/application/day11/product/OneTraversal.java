package com.product.application.day11.product;

//One Traversal Solution - O(n) Time and O(1) Space

public class OneTraversal {

	static int maxProfit(int[] prices) {
		int minSoFar = prices[0];
		int res = 0;

		for (int i = 1; i < prices.length; i++) {

			minSoFar = Math.min(minSoFar, prices[i]);

			res = Math.max(res, prices[i] - minSoFar);
		}
		return res;
	}

	public static void main(String[] args) {

		int[] prices = { 7, 10, 1, 3, 6, 9, 2, 5, 11 };
		System.out.println(maxProfit(prices));

	}

}
