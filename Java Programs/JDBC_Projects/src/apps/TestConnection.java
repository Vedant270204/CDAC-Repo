package apps;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class TestConnection {

	public static void main(String[] args) {
		
		try {
			//1. - loads driver in memory and registers itself with Driver Manager
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			// 2. - actual socket connection between application and database
			
			String jdbcurl = "jdbc:mysql://localhost:3306/cdac";
			String username = "root";
			String password = "123123";
			
			try {
				Connection con=DriverManager.getConnection(jdbcurl, username, password);
				System.out.println("Connection established");
			} catch (SQLException e) {
				
				System.out.println("db connection error");
			}
		} catch (ClassNotFoundException e) {
			
			System.out.println("Driver not found");
		}
	}

}
