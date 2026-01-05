package com.miniProject.Food;

import java.util.Scanner;

public class GuestOperation {
	
	public static void guestMenu() {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("----Guest Menu----");
		System.out.println("1.Show Food Items");
		System.out.println("2.Exit");
		System.out.println("Enter choice");
			
			FoodServices.foodItems();
	
			System.out.println("Thank you Guest");
			
		}
	}

