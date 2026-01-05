package com.miniProject.Food;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class AdminOperation {

	public static void adminMenu() {
	
		Scanner sc = new Scanner(System.in);
		
		try {
			Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/ecommerce","root","Samruddhi2003");
			
			System.out.println("Enter ID");
			int id = sc.nextInt();
			
			System.out.println("Enter Name");
			String name=sc.next();
			
			System.out.println("Enter Description");
			String descriction = sc.next();
			
			System.out.println("Enter Price");
			double price = sc.nextDouble();
			
			System.out.println("Enter Quantity");
			int quantity = sc.nextInt();
			
			PreparedStatement ps=connection.prepareStatement("Insert into products values(?,?,?,?,?)");
			
			ps.setInt(1, id);
			ps.setString(2, name);
			ps.setString(3, descriction);
			ps.setDouble(4, price);
			ps.setInt(5, quantity);
			ps.executeUpdate();
			
			System.out.println("Food Iteams Added Successfuly");
			
			connection.close();
			
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	}
