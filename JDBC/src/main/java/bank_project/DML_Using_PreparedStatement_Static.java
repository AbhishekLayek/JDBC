package bank_project;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DML_Using_PreparedStatement_Static {
	public static void main(String[] args) {
		try {
			
			// 1. Load Driver Software
			Class.forName("org.postgresql.Driver");
			
			// 2. Create Connection Object
			Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/jdbcdb", "postgres", "root");
			
			// 3. Create PreparedStatement Object
			
			// PreparedStatement pstmt = con.prepareStatement("insert into bank values(68928292383,'Rabiranjan Mondal','rabi12@gmail.com',9305462132,'Savings',805000)");
			
			// PreparedStatement pstmt = con.prepareStatement("update bank set \"Email_Id\" = 'abhisheklayek86@gmail.com' where \"Account_No\" = 40392689038");
			
			PreparedStatement pstmt = con.prepareStatement("delete from bank where \"Account_No\" = 68928292383");
			
			// 4. Execute Query
			int n = pstmt.executeUpdate();
			System.out.println(n + " Row Modified");
			
			con.close();
		}
		catch(ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}
}
