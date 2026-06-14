/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DBUtls;

import java.sql.*;
import java.util.*;

/**
 *
 * @author lmqua
 */
public class UserDAO {
          public Users login(String userName, String password) throws Exception {

        String sql =
                "SELECT LastName, isAdmin "
                + "FROM Registration "
                + "WHERE UserName=? AND Password=?";  // lay coquery o databse lastname vs admin trong bang resigeteriation
 
        try (
                Connection cn = DBUtils.getConnection();
                PreparedStatement ps =
                        cn.prepareStatement(sql)
        ) {

            ps.setString(1, userName);
            ps.setString(2, password); // lay du lieu tu ng dung nhap vao

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                String lastName =
                        rs.getString("LastName");

                boolean isAdmin =
                        rs.getBoolean("isAdmin");

             return new Users(userName, password, lastName, isAdmin);
                
            }
        }

        return null;
    }
}
