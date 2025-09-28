package bank_project;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Delete_Using_ExecuteUpdate {
	public static void main(String[] args) {
		try{
			
			// 1. Load Driver Software
			Class.forName("org.postgresql.Driver");
			
			// 2. Create Connection Object
			Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/jdbcdb", "postgres", "root");
			
			// 3. Create Statement Object
			Statement stmt = con.createStatement();
			
			// 4. Execute Query : Delete Into Bank Using executeUpdate()
			int n = stmt.executeUpdate("delete from bank where \"Account_No\" = 77392689828");
			
		
			System.out.println(n + " Rows Deleted Successfully...");
		}
		catch(ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}
}
