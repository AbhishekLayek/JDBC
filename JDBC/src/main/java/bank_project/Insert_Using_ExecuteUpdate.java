package bank_project;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Insert_Using_ExecuteUpdate {
	public static void main(String[] args) {
		try{
			
			// 1. Load Driver Software
			Class.forName("org.postgresql.Driver");
			
			// 2. Create Connection Object
			Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/jdbcdb", "postgres", "root");
			
			// 3. Create Statement Object
			Statement stmt = con.createStatement();
			
			// 4. Execute Query : Insert Into Bank Using executeUpdate()
			int n = stmt.executeUpdate("insert into bank values(98217346521, 'Koustav Ghosh' , 'kostavghosh420@gmail.com' , 9309474687, 'Savings' , 100000), (83210937281, 'Subham Roy' , 'subham78@gmail.com' , 9832738972, 'Fixed' , 2000000)");
		
			System.out.println(n + " Rows Inserted Successfully...");
		}
		catch(ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}
}
