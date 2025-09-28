package com.jsp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class ExecuteUpdate {
	public static void main(String[] args) {
		try {
			// 1. Load Driver Software
			Class.forName("org.postgresql.Driver");
			
			// 2. Create Connection Object
			Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/jdbcdb", "postgres", "root");
			
			// 3. Create Statement Object
			Statement stmt = con.createStatement();
			
			// 4. Execute DML Query By Using Execute Update
			int n = stmt.executeUpdate("insert into student values(102, 'Raktim Patra' , 'raktimpatra5@gmail.com' , 'Rakt123' , 7036782828),(103, 'Deep Paramanik' , 'deep@gmail.com' , 'deep@14' , 9823456721),(104, 'Sayan Mondal' , 'sayan8686@gmail.com' , 'sayan12' , 9063498721)");
			
			System.out.println(n + " Records Are Inserted");
			
			// 5. Close Connectivity
			con.close();
		}
		catch(ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}
}
