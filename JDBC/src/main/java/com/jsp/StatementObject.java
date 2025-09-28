package com.jsp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class StatementObject {
	public static void main(String[] args) {
		try {
			
			// 1. Load Driver Software
			Class.forName("org.postgresql.Driver");
			
			// 2. Create Connection Object
			Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/jdbcdb", "postgres", "root");
			
			// 3. Create Statement Object
			Statement stmt = con.createStatement();
			System.out.println(stmt);
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
