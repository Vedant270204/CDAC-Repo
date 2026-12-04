package apps;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class PreparedStatements {

    public static void main(String[] args) throws Exception {
        
        // 1. Define your database credentials
        String jdbcurl = "jdbc:mysql://localhost:3306/cdac";
        String username = "root";
        String password = "123123";
        
        // 2. Establish the connection
        Connection con = DriverManager.getConnection(jdbcurl, username, password);
        System.out.println("Connection established");
        
        // 3. Prepare the query with ? placeholders
        String query = "SELECT empno, ename, sal, deptno FROM emp WHERE deptno = ? AND sal > ?";
        PreparedStatement ps = con.prepareStatement(query);
        
        // 4. Replace placeholders with actual values BEFORE executing
        ps.setInt(1, 30);
        ps.setFloat(2, 1600);
        
        // 5. Execute the query and get the ResultSet
        ResultSet rs = ps.executeQuery();
        
        // 6. Loop through the results
        while (rs.next()) {
            System.out.print(rs.getInt(1) + " ");    // empno
            System.out.print(rs.getString(2) + " "); // ename
            System.out.print(rs.getFloat(3) + " ");  // sal
            System.out.print(rs.getInt(4) + " ");    // deptno
            System.out.println();
        }
        
        // 7. Close resources
        rs.close();
        ps.close();
        con.close();
    }
}
