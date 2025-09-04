package com.codegnan.controlStatments;

import java.util.Scanner;

public class CanteenSystem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     Scanner sc=new Scanner(System.in);
     int teaPrice=10,cofeePrice=14,samosaPrice=20;
     int teaQty=0,cofeeQty=0,samosaQty=0;
     int choice=0;
     double taxRate=0.05;
     do {
    	 System.out.println("||============Cateeen Menu=========");
    	 System.out.println("||=============1.view Menu==========");
    	 System.out.println("||============2.order Items=====");
    	 System.out.println("||===========3.view Bill========");
      	 System.out.println("||===========4.check out and Exit========");
      	 System.out.println("Enter your choice");
      	 choice=sc.nextInt();
      	 switch(choice) {
      	 case 1:
      		 System.out.println("=========Menu=======");
      		 System.out.println("1.tea -$"+teaPrice);
      		 System.out.println("2.cofee -$ "+cofeePrice);
      		 System.out.println("3.samosa -$ "+samosaPrice);
      		 break;
      	 case 2:
      		 System.out.println("enter number in Items");
      		 int item=sc.nextInt();
      		 System.out.println("enter quantity");
      		 int qty=sc.nextInt();
      		 if(qty >0) {
      			 System.out.println("quantity must be grater than zero");
      			 break;
      		 }
      	 
      	 
      		 switch(item) {
      		 case 1:
      			 teaQty+=qty;
      			 System.out.println(qty +"tea(s) added");
      			 break;
      		case 2:
     			 cofeeQty+=qty;
     			 System.out.println(qty +"cofee(s) added");
     			 break;
      		case 3:
     			 samosaQty+=qty;
     			 System.out.println(qty +"samosa(s) added");
     			 break;
     			 default:
     				 System.out.println("Invalid item number "+" .please choose between 1-3");
     				 break;

      		 }
      		 break;
      	 case 3:
      		 int teaTotal=teaQty*teaPrice;
      		int cofeeTotal=cofeeQty*teaPrice;
      		int samosaTotal=samosaQty*samosaPrice;
      		int subTotal=teaTotal+cofeeTotal+samosaTotal;
      		double tax=taxRate *subTotal;
      		double grandTotal=subTotal *tax;
      		System.out.println("======Bill======");
      		if(teaQty>0) {
      			System.out.println("tea x:" + teaQty + "=$"  +teaTotal);
      		}
      		if(cofeeQty>0) {
      			System.out.println("cofee x: " + cofeeQty + "=$"+ cofeeTotal);
      		}if(samosaQty>0) {
      			System.out.println("samosa x: " + samosaQty + "=$"+ samosaTotal);
      		}
      		if(subTotal==0) {
      			System.out.println("no items orderd yet");
      		}else {
      			System.out.println("sub total" +subTotal);
      			System.out.println("tax(5%)" +tax);
      			System.out.println("tota=" +grandTotal);
      			
      		}
      		break;
      	 case 4:
      		 System.out.println("thnak you existing system");
      		 break;
      		 default:
      			 System.out.println("in valid choice."+ "plz enetr a number from 1 to 4");
      			 break;
     }
      
	}
     while(choice!=4);
  	 sc.close();
       
	}

}
