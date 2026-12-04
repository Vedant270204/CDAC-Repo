package apps;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Types;

public class CallableStatementDemo {

    public static void main(String[] args) throws Exception {

        Class.forName("com.mysql.cj.jdbc.Driver");

        String jdbcurl = "jdbc:mysql://localhost:3306/cdac";
        String username = "root";
        String password = "123123";

        Connection con = DriverManager.getConnection(jdbcurl, username, password);

        // Prepare the stored procedure call
        CallableStatement cs = con.prepareCall("{ call getTotalSalary(?, ?) }");

        // 1. Set the IN parameter (eno = 7499)
        cs.setInt(1, 7499);

        // 2. Register the OUT parameter (s is FLOAT)
        cs.registerOutParameter(2, Types.FLOAT);

        // 3. Execute the stored procedure
        cs.execute();

        // 4. Retrieve the value from the OUT parameter
        float totalSalary = cs.getFloat(2);
        System.out.println("Total Salary for Emp 7499: " + totalSalary);

        // 5. Close resources
        cs.close();
        con.close();
    }
}
