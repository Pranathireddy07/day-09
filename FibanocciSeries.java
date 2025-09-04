package com.codegnan.controlStatments;

import java.util.Scanner;

public class FibanocciSeries {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
  Scanner sc=new Scanner(System.in);
  System.out.println("enter the number");
  int num=sc.nextInt();
  int first=0;
  int second=1;
  System.out.println("the fibonacci series");
  for(int i=1;i<=num;i++) {
	  System.out.println(first +" ");
	  int next=first+second;
	  first=second;
	  second=next;
  }
  sc.close();
  
  
	}

}
