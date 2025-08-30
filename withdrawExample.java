package com.codegnan.controlStatments;

import java.util.Scanner;

public class withdrawExample {

	public static void main(String[] args) {
		Scanner scanner =new Scanner(System.in);
		double accountBalance=50000.0;
	    System.out.println("enter the amount");
		double withDrawAmount=scanner.nextDouble();
		if(withDrawAmount<=accountBalance) {
			accountBalance-=withDrawAmount;
			System.out.println("with draw amount"+withDrawAmount+"available balance"+accountBalance);
			;
		}else {
			System.out.println("insuffienct balance");
			
		}
		scanner.close();

	}

}
