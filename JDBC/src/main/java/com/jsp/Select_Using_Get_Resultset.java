package com.jsp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Select_Using_Get_Resultset {
	public static void main(String[] args) {
		try {
			
			// 1. Load Driver Software
			Class.forName("org.postgresql.Driver");
			
			// 2. Create Connection Object
			Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/jdbcdb", "postgres", "root");
			
			// 3. Create Statement Object
			Statement stmt = con.createStatement();
			
			// 4. Execute Query
			
			boolean b = stmt.execute("select * from student");
			
			if(b) {
				ResultSet rs = stmt.getResultSet();
				
				while(rs.next()) {
					int id = rs.getInt(1);
					String name = rs.getString(2);
					String email = rs.getString("email");
					String password = rs.getString("password");
					Long mob = rs.getLong(5);
					
					System.out.println(id + " " + name + " " + email + " " + password + " " + mob);
				}
			}
			
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
