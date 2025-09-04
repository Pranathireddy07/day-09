package com.codegnan.controlStatments;

import java.util.Scanner;

public class SwitchAtm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    Scanner sc=new Scanner(System.in);
    double balance=50000;
    int pin=1234;
    int enteredPin;
    System.out.println("ënter your pin");
    enteredPin=sc.nextInt();
    if(enteredPin!=pin) {
    	System.out.println("ïncorrect pin");
    	return;
    }int choice;
    
    System.out.println("enter your choice");
    System.out.println("||===========||");
    System.out.println("||====== ATM menu========");
    System.out.println("||====== 1. check balance========");
    System.out.println("||====== 2.deposit=======");
    System.out.println("||====== 3.withdraw=======");
    System.out.println("||====== 4.exit========");
    System.out.println("||===============||");
    choice=sc.nextInt();
    switch(choice) {
    case 1:
    	System.out.println("your balance"+balance);
    	break;
    case 2:
    	System.out.println("enter deposit amount: ");
    	double depositAmount=sc.nextDouble();
    	if(depositAmount%100==0) {
    		System.out.println("please enter deposit multiple of 100 like:"+"[700,500,600,1000");
    	}else {
    		if(depositAmount<500) {
    			System.out.println("plz deposit more than 500");
    			
    		}else {
    			balance+=depositAmount;
    			System.out.println("Deposited:" +depositAmount+ "sucessfully updates balance"+balance);
    		}
    	}
    	 break;
    case 3:
    	System.out.println("enter the withdraw amount");
    	double withDrawAmount=sc.nextDouble();
    	if(withDrawAmount%100==0) {
    		System.out.println("please enter deposit multiple of 100 like:"+"[700,500,600,1000");
    	}else {
    		if(withDrawAmount<500) {
    			System.out.println("plz deposit more than 500");
    			
    		}else {
    			if(withDrawAmount >balance) {
    				System.out.println("insuffiecnt balance");
    			}else {
    			balance-=withDrawAmount;
    			System.out.println("Deposited:" +withDrawAmount+ "sucessfully updates balance"+balance);
    		}
    	}
    }
    break;
    case 4:
    	System.out.println("existting thamk you for using atm");
    	break;
    	default:
    		System.out.println("invalid choice0"+"plzz entert the valid option");
    		break;
	} sc.close();
	}
}
