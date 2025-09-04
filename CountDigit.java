package com.codegnan.controlStatments;

import java.util.Scanner;

public class CountDigit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 Scanner sc=new Scanner(System.in);
 System.out.println("ënter a number");
 int number=sc.nextInt();
 int count=0;
 while(number !=0) {
	 number /=10;
	 count++;
 }
 System.out.println("the count of digits in a given number is" +count);
 
	}

}
