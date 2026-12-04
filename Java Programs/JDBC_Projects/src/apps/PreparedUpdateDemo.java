package apps;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
public class PreparedUpdateDemo {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
Class.forName("com.mysql.cj.jdbc.Driver");
		

		String jdbcurl = "jdbc:mysql://localhost:3306/cdac";
		String username = "root";
		String password = "123123";
		
		Connection con=DriverManager.getConnection(jdbcurl, username, password);
			System.out.println("Connection established");
			
			String query1 = "update  emp set sal=? where empno=?";
			PreparedStatement ps1 = con.prepareStatement(query1);
			
			ps1.setFloat(1, 500);
			ps1.setInt(2, 7521);
			
			int rs1 = ps1.executeUpdate();
			System.out.println(ps1+" rows modified");
			
			  ps1.close();
			  con.close();

	}

}
