package bank_project;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Select_Using_PreparedStatement_Static {
	public static void main(String[] args) {
		try {
			
			// 1. Load Driver Software
			Class.forName("org.postgresql.Driver");
			
			// 2. Create Connection Object
			Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/jdbcdb", "postgres", "root");
			
			// 3. Create PreparedStatement Object
			
			PreparedStatement pstmt = con.prepareStatement("select * from bank where \"Account_No\" = 40392689038");
			
			// 4. Execute Query
			ResultSet rs = pstmt.executeQuery();
			while(rs.next()) {
				System.out.println(rs.getLong(1) + " " + rs.getString(2) + " " + rs.getString(3) + " " + rs.getLong(4) + " " + rs.getString(5) + " " + rs.getLong(6));
			}
		}
		catch(ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}
}
