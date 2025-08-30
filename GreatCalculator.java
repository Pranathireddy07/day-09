package com.codegnan.controlStatments;

import java.util.Scanner;

public class GreatCalculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner=new Scanner(System.in);
		System.out.println("enter the score");
		int marks=scanner.nextInt();
		if(marks>=90){
			System.out.println("the grade:0");
		}else {
			if(marks>=80){
				System.out.println("the grade: s");
			}else {
				if(marks>=70) {
					System.out.println("the grade id: a");
				}else {
						if(marks>=60) {
							System.out.println("the grade is:b");
						}else {
							if(marks>=50) {
								System.out.println("grade:c");
							}else {
								if(marks>35) {
									System.out.println("grade:d");
								
								}else {
									System.out.println("grade:f");
							}
						}
					}
				}
			}
			
		}
		
	}

}
