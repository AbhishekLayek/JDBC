package com.jsp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ExecuteQuery {
	public static void main(String[] args) {
		try {
			// 1. Load Driver Software
			Class.forName("org.postgresql.Driver");
			
			// 2. Create Connection Object
			Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/jdbcdb", "postgres", "root");
			
			// 3. Create Statement Object
			Statement stmt = con.createStatement();
			
			// 4. Execute DQL Query By Using Execute Query
			ResultSet rs = stmt.executeQuery("select * from student");
			
			while(rs.next()) {
				int id = rs.getInt(1);
				String name = rs.getString(2);
				String email_id = rs.getString(3);
				String password = rs.getString(4);
				Long mob = rs.getLong(5);
				
				System.out.println(id + "  " + name + "  " + email_id + "  " + password + "  " + mob);
			}
			
			
			// 5. Close Connectivity
			con.close();
		}
		catch(ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}
}
