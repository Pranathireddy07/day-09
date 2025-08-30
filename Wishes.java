package com.codegnan.controlStatments;

import java.util.Scanner;

public class Wishes {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner=new Scanner(System.in);
		System.out.println("enter the place:");
		String city=scanner.nextLine();
		if(city.equalsIgnoreCase("hyderabad")) {
			System.out.println("hello hyderabadi adaab");
		
		}else {
			if(city.equalsIgnoreCase("bamglore")) {	
			 System.out.println("hello kanadian");
			}else {
				if(city.equalsIgnoreCase("chennai")) {
					System.out.println("hello madrasi vanakam");
				}else {
					System.out.println("please enter the valis city name");
				}
			}
		}
		
		
	}

} 
