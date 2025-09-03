package com.codegnan.javafundamentals;

import java.util.Scanner;

public class DiscountCalculater {

	public static void main(String[] args) {
		Scanner Scanner = new Scanner(System.in);
		System.out.println("Enter purchase amount:");
		double purchaseAmount = Scanner.nextDouble();
		double discount=(purchaseAmount>=100)?0.2:(purchaseAmount>=50)?0.1:0.0;
		double discountAmount=purchaseAmount*discount;
		
		double remainingAmount=purchaseAmount-discountAmount;
		
		double percentDiscount=discount*100;
		System.out.println("amount after applying:"+percentDiscount + "%discount is:"+ remainingAmount);
		System.out.println("Discount applied is:"+discountAmount);
		Scanner.close();
		
		

	}

}

