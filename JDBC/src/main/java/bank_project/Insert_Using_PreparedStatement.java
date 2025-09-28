package bank_project;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Insert_Using_PreparedStatement {
	public static void main(String[] args) {
		try {
			
			// 1. Load Driver Software                                                                                                                                                  
			Class.forName("org.postgresql.Driver");
			
			// 2. Create Connection Object
			Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/jdbcdb", "postgres", "root");
			
			// 3. Create PreparedStatement Object
			
			PreparedStatement pstmt = con.prepareStatement("insert into bank values(?,?,?,?,?,?) , (?,?,?,?,?,?)");
			
			// Set The Values
			pstmt.setLong(1, 98217345089L);
			pstmt.setString(2, "Deep Paramanik");
			pstmt.setString(3, "deep202gmail.com");
			pstmt.setLong(4, 9820393089L);
			pstmt.setString(5, "Savings");
			pstmt.setLong(6, 800000L);
			pstmt.setLong(7, 98217343689L);
			pstmt.setString(8, "Rakesh Manna");
			pstmt.setString(9, "rakesh112gmail.com");
			pstmt.setLong(10, 9820393229L);
			pstmt.setString(11, "Savings");
			pstmt.setLong(12, 900000L);
			
			// 4. Execute Query
			int n = pstmt.executeUpdate();
			System.out.println(n + " Rows Are Inserted");
		}
		catch(ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}
}
