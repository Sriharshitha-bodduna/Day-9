package com.codegnan.controlstatements;

import java.util.Scanner;

public class HotelPricing {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int room = sc.nextInt();
		int season = sc.nextInt();
		int price = 0;
		switch (room) {
			case 1:
				if (season == 1)
					price = 100;
				else if (season == 2)
					price = 80;
				else
					System.out.println("Invalid Input");
				break;
			case 2:
				if (season == 1)
					price = 200;
				else if (season == 2)
					price = 150;
				else 
					System.out.println("Invalid Input");
				break;
				
			default:
				System.out.println("Invalid Input");
				sc.close();
				return;
		}
		if (price != 0)
			System.out.println("$" + price);
		sc.close();
	}
}
