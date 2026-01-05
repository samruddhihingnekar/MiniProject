package com.miniProject.Food;

import java.util.Scanner;

public class MainApp {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("1.Guest");
		System.out.println("2.User");
		System.out.println("3.Admin");
		System.out.println("Select Role");
		
		int choice = sc.nextInt();
		
		switch(choice) {
		case 1:
		GuestOperation.guestMenu();
		
		case 2:
		UserOperation.userMenu();
		
		case 3:
		AdminOperation.adminMenu();
		
		default:
			System.out.println("Invalid");
		}

	}

}
