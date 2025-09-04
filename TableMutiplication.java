package com.codegnan.controlStatments;

import java.util.Scanner;

public class TableMutiplication {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("ënter a number");
		int number=sc.nextInt();
		System.out.println("mutiplication table:" +number);
		for(int i=1;i<=20;i++) {
		System.out.println(number +"*" + i + "=" + (number * i));

	}
		sc.close();

}
}