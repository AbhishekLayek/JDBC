package bank_project;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Select_Record_Based_On_AccNo_Using_ResultSet {
	public static void main(String[] args) {
		try {
			
			// 1. Load Driver Software
			Class.forName("org.postgresql.Driver");
			
			// 2. Create Connection Object
			Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/jdbcdb", "postgres", "root");
			
			// 3. Create Statement Object
			Statement stmt = con.createStatement();
			
			// 4. Execute Query
			boolean b = stmt.execute(" select * from bank where \"Account_No\" = 40392689038");
			
			if(b) {
				ResultSet rs = stmt.getResultSet();
				
				while(rs.next()) {
					
					Long acc_no = rs.getLong(1);
					String user_name = rs.getString(2);
					String email_id = rs.getString(3);
					Long mob_no = rs.getLong(4);
					String acc_type = rs.getString(5);
					Long balance = rs.getLong(6);
					
					System.out.println(acc_no + " " + user_name + " " + email_id + " " + mob_no + " " + acc_type + " " + balance);
				}
			}
			
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
