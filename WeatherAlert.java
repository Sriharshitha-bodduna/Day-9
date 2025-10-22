package com.codegnan.controlstatements;

import java.util.Scanner;

public class WeatherAlert {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int code = sc.nextInt();
		int temp = sc.nextInt();
		switch (code) {
			case 1:
				System.out.println("Sunny");
				break;
			case 2:
				System.out.println("Rainy");
				break;
			case 3:
				if (temp < 10)
					System.out.println("Severse Warning");
				else 
					System.out.println("Stormy");
				break;
			
				default:
					System.out.println("Invalid Condition");
		}
		sc.close();
	}

}
