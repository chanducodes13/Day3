package com.codegnan.javafundamentals;

import java.util.Scanner;

public class CompoundIntrest {
	public static void main(String[] args) {
		Scanner Scanner=new Scanner(System.in);
		
		System.out.println("principal");
		double principal=Scanner.nextDouble();
		
		System.out.println("rate");
		double rate=Scanner.nextDouble();
		
		System.out.println("time");
		int time=Scanner.nextInt();
		
		double amount=principal*Math.pow(1+rate/100,time);
		System.out.println("Total amount is:"+amount);
		double intrest=amount-principal;
		System.out.println("compound intrest:"+intrest);
		Scanner.close();
		}
}

