package com.codegnan.controlstatements;

import java.util.Scanner;

public class TaxCalculator1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int code = sc.nextInt();
		int income = sc.nextInt();
		double tax = 0;
		switch (code) {
			case 1:
				tax = income * 0.05;
				System.out.println((int) tax);
				break;
			case 2:
				tax = income * 0.06;
				System.out.println((int) tax);
				break;
			case 3:
				tax = income * 0.07;
				System.out.println((int) tax);
				break;
			case 4:
				tax = income * 0.08;
				System.out.println((int) tax);
				break;
			
			default:
				System.out.println("Invalid Region");
		}
		sc.close()
;	}

}
