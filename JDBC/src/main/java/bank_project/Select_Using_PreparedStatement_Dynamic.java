package bank_project;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Select_Using_PreparedStatement_Dynamic {
	public static void main(String[] args) {
		try {
			Scanner sc = new Scanner(System.in);

			// 1. Load Driver Software
			Class.forName("org.postgresql.Driver");
			
			// 2. Create Connection Object
			Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/jdbcdb", "postgres", "root");
			
			// 3. Create PreparedStatement Object
			
			PreparedStatement pstmt = con.prepareStatement("select * from bank where \"Email_Id\" = ?" );
			
			
			
			// Set The Values
			System.out.print("Enter The Email Id You Want To Fetch: ");
			String email = sc.nextLine();
			pstmt.setString(1, email);
			
			// 4. Execute Query
			ResultSet rs = pstmt.executeQuery();
			
			while(rs.next()) {
				System.out.println(rs.getLong(1) + " " + rs.getString(2) + " " + rs.getString(3) + " " + rs.getLong(4) + " " + rs.getString(5) + " " + rs.getLong(6));
			}
			sc.close();
		}
		catch(ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}
}
