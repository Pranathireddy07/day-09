package com.codegnan.controlStatments;

import java.util.Scanner;

public class AmrmStrongNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 Scanner sc=new Scanner(System.in);
 System.out.println("enter a number");
 int num=sc.nextInt();
 int original=num;
 int sum=0;
 int digits=String.valueOf(num).length();
 while (num >0) {
	 int digit=num %10;
	 int power=1;
	 for(int i=0;i<digits;i++) {
		 power*=digit;
		 
	 }
	 sum+=power;
	 num=num/10;
 }
 if (sum==original) {
	 System.out.println("ArmStrong");
 }else {
	 System.out.println("not ArmStrong");
 }
 sc.close();
	}

}
