package bank_project;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Insert_Bank_Details {
	public static void main(String[] args) {
		try {
			
			// 1. Load Driver Software
			Class.forName("org.postgresql.Driver");
			
			// 2. Create Connection Object
			Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/jdbcdb", "postgres", "root");
			
			// 3. Create Statement Object
			Statement stmt = con.createStatement();
			
			// 4. Execute Query
			
			boolean b = stmt.execute("insert into bank values(40392689038, 'Abhishek', 'abhisheklayek86@gmil.com', 8101541095, 'Savings', 30000);\r\n"
					+ "insert into bank values(50392689056, 'Raktim', 'raktim50@gmil.com', 7054689452, 'Savings', 80000);\r\n"
					+ "insert into bank values(77392689828, 'Deep', 'deepparamanik12@gmil.com', 7086795643, 'Savings', 900000);\r\n"
					+ "insert into bank values(40392689125, 'Sayan', 'sayanmondal767@gmil.com', 9075325332, 'Fixed', 1000000);\r\n"
					+ "insert into bank values(94392689564, 'Rahul Pal', 'rahulpal2001@gmil.com', 7697456890, 'Fixed', 2500000);\r\n"
					+ "insert into bank values(89872686890, 'Koustav Rana', 'koustavrana92@gmil.com', 8978654532, 'Savings', 90000)");
			
			System.out.println(b);
			System.out.println("Data Inserted Successfully...");
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
