package apps;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class SimpleStatement {

	public static void main(String[] args) {
		
		Connection con = null;
		Statement stmt = null;
		ResultSet rs = null;
		try {
			//1. - loads driver in memory and registers itself with Driver Manager
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			// 2. - actual socket connection between application and database
			
			String jdbcurl = "jdbc:mysql://localhost:3306/cdac";
			String username = "root";
			String password = "123123";
			
			try {
				 con=DriverManager.getConnection(jdbcurl, username, password);
				System.out.println("Connection established");
				
				// 3 create the statement
				String query = "select * from emp";
				 stmt = con.createStatement();  // empty container
				
				//4. executing statements
				 rs= stmt.executeQuery(query);
				
				//moves the record pointer and returns true/false
				while(rs.next()) {
					System.out.print(rs.getInt(1)+" ");      //empid
					System.out.print(rs.getString(2)+" ");   //empname
					System.out.print(rs.getString(3)+" ");  //empjob
					System.out.print(rs.getDate(5)+" ");    //hiredate
					System.out.println();
				}
				
			} catch (SQLException e) {
				
				System.out.println("db connection error");
			}
		} catch (ClassNotFoundException e) {
			
			System.out.println("Driver not found");
		}
		finally {
			try {
			rs.close();
			stmt.close();
			con.close();
			}
			catch(SQLException e) {
				e.printStackTrace();
			}
		}
	}

	}


