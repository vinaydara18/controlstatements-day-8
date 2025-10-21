package com.codegnan.controlstatements;

import java.util.Scanner;

public class BasicIfDemo {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		int number=sc.nextInt();
		//if Syntax
		if(number>0) { 
			System.out.println("The number"+ number + "is positive");		
		}else {
			//there is no specific logic to execute here
			System.out.println("The number"+ number + "is negative");
		}
		System.out.println("Not positive");
		sc.close();
				

	}

}
