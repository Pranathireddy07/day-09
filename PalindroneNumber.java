package com.codegnan.controlStatments;

import java.util.Scanner;

public class PalindroneNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	Scanner sc=new Scanner(System.in);
	System.out.println("ënter a number ");
	int number=sc.nextInt();
	int originalNumber=number;
	int palindroneNumber=0;
	while(number !=0) {
	int digit=number %10;
	palindroneNumber= palindroneNumber* 10 + digit;
	number =number/10;
	}
	if (originalNumber==palindroneNumber) {
		System.out.println("palindrone");
	}else {
		System.out.println("Not palindrone");
	}

}
}

