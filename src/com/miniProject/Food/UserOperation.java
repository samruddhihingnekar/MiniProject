package com.miniProject.Food;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class UserOperation {
	
	public static void userMenu() {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("----User Menu");
		System.out.println("1.View Food Item");
		System.out.println("2.Buy Food Item");
		
		FoodServices.foodItems();
		
		try {
			Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/ecommerce","root","Samruddhi2003");
			
			System.out.println("Enter Food Id");
			int id =sc.nextInt();
			
			System.out.println("Enter Product Quantity");
			int quantity = sc.nextInt();
			
			PreparedStatement ps = connection.prepareStatement("Select Price , quantity from Product id");
			ps.setInt(1, quantity);
			ResultSet rs = ps.executeQuery();
			
			if(rs.next()) {
				double price=rs.getDouble(1);
				int available = rs.getInt(2);
				
			if(quantity <=available) {
				double bill = price*quantity;
				
			PreparedStatement update = connection.prepareStatement("Update product ,quantity =? id=?");
			update.setInt(1, available);
			update.setInt(2, id);
			update.executeUpdate();
			
			System.out.println("Order Successful");
			System.out.println("Tatal Bill =" +bill);
			}	
			}
			connection.close();
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
}
