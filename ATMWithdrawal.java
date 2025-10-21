package com.codegnan.controlstatements;

import java.util.Scanner;

public class ATMWithdrawal {

	public static void main(String[] args) {
		double balance=10000;
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter withdraw amount");
		double withdrawAmount=scanner.nextDouble();
		if(withdrawAmount<=balance) {
			balance -= withdrawAmount;
			System.out.println("withdrawal succesful.Remaing balance is" + balance );
		}else{
			System.out.println("Insufficient funds");
		scanner.close();
		
		
		
		
		
		}
	}

}
