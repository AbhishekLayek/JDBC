package bank_project;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Update_Using_ExecuteUpdate {
	public static void main(String[] args) {
		try{
			
			// 1. Load Driver Software
			Class.forName("org.postgresql.Driver");
			
			// 2. Create Connection Object
			Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/jdbcdb", "postgres", "root");
			
			// 3. Create Statement Object
			Statement stmt = con.createStatement();
			
			// 4. Execute Query : Update Into Bank Using executeUpdate()
			int n = stmt.executeUpdate("update bank set \"User_Name\" = 'Raktim Patra' where \"Account_No\" = 50392689056");
			
		
			System.out.println(n + " Rows Updated Successfully...");
		}
		catch(ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}
}