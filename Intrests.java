package com.codegnan.javafundamentals;

import java.util.Scanner;

public class Intrests {

	public static void main(String[] args) {
	Scanner Scanner = new Scanner(System.in);
	
	System.out.println("Enter principle");
	double principle=Scanner.nextDouble();
	
	System.out.println("Enter time"); 
	int time=Scanner.nextInt();
	
	System.out.println("rate");
	double rate=Scanner.nextDouble();
	
	double simpleintrest=(principle*time*rate)/100.0;
	System.out.println("the simple intrest:"+simpleintrest);
	double sum=simpleintrest+principle;
	System.out.println("the amount is:"+sum);
	
	double amount=principle*Math.pow(1+rate/100.0,time);
	System.out.println("Total amount is:"+amount);
	double intrest=amount-principle;
	System.out.println("compound intrest:"+intrest);
	Scanner.close();
	}

}
