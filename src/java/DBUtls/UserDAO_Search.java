package DBUtls;

import java.sql.*;
import java.util.*;

public class UserDAO_Search{

    public List<Users> searchUserByLastName(String searchValue)
            throws Exception {

        List<Users> list = new ArrayList<>();

        String sql =
                "SELECT UserName, Password, LastName, isAdmin "
                + "FROM Registration "
                + "WHERE LastName LIKE ?";

        try (
                Connection cn = DBUtils.getConnection();
                PreparedStatement ps = cn.prepareStatement(sql)
        ) {
            ps.setString(1, "%" + searchValue + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Users user = new Users(
                        rs.getString("UserName"),
                        rs.getString("Password"),
                        rs.getString("LastName"),
                        rs.getBoolean("isAdmin")
                );

                list.add(user);
            }
        }

        return list;
    }
}