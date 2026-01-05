package com.miniProject.Food;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class FoodServices {

	public static void foodItems(){
		try {
			String insertSql = "insert into products(id,description,name,price,quantity) "
					+ "values(?,?,?,?,?);";
			//Load The driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			//Established the connection
			Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/ecommerce","root","Samruddhi2003");
			
			//Prepare Statement
			Statement stm = connection.createStatement();
			
			//Submit Query
			ResultSet rs = stm.executeQuery("select * from products");
			
			System.out.println("id, Descrption ,Name, Price, Quantity ");
			
			connection.close();
			
		}catch (Exception e){
			e.printStackTrace();
			
		}
		
	}
}
