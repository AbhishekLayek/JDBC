package com.jsp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class PreparedStatementClass {
	public static void main(String[] args) {
		try {
			// 1. Load Driver Software
			Class.forName("org.postgresql.Driver");
			
			// 2. Create Connection Object
			Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/jdbcdb", "postgres", "root");
			
			// 3. Create PreparedStatement Object
			PreparedStatement pstmt = con.prepareStatement("insert into student values(?,?,?,?,?)");  // --> Compilation
			
			// Set The Values In The Dynamic Query
			pstmt.setInt(1, 105);
			pstmt.setString(2, "Koustav Ghosh");
			pstmt.setString(3, "k123@gmail.com");
			pstmt.setString(4, "k1234");
			pstmt.setLong(5, 9736272617L);
			
			// 4. Execute Query
			int n = pstmt.executeUpdate();
			System.out.println(n + " Records Inserted...");
			
			// 5. Close Connectivity
			con.close();
		}
		catch(ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}
}
