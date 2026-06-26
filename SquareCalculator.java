package com.prajwal;

public class SquareCalculator {
	 int Square(int n) {
		 return n*n;
	 }
	 
	public static void main(String[] args) { 
		SquareCalculator obj = new SquareCalculator();
		int result = obj.Square(5);
		System.out.println("sq of 5 is " + result);

	}

}
