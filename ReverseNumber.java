package com.codegnan.controlStatments;

import java.util.Scanner;

public class ReverseNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	Scanner sc=new Scanner(System.in);
	System.out.println("ënter a number ");
	int number=sc.nextInt();
	int originalNumber=number;
	int reverseNumber=0;
	while(number !=0) {
	int rem=number %10;
	reverseNumber=reverseNumber * 10 + rem ;
	number =number/10;
	}
	if(reverseNumber<0) {
		reverseNumber = -reverseNumber;
	}
	System.out.println("the number is "+ originalNumber+ "ïs" +reverseNumber);
    sc.close();

}
}

