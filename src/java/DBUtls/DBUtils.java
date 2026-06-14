/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DBUtls;

import java.sql.Connection;
import java.sql.DriverManager;
/**
 *
 * @author lmqua
 */
// ket noi database
public class DBUtils {
     public static Connection getConnection() throws Exception {
        Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");

        String url =
            "jdbc:sqlserver://localhost:1433;databaseName=SampleDB"; // doi ten database o day

        return DriverManager.getConnection(url, "sa", "12345");
    }
}
