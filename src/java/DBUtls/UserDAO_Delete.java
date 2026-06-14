package DBUtls;

import java.sql.*;

public class UserDAO_Delete {

    public boolean deleteUser(String userName) throws Exception {

        String sql =
                "DELETE FROM Registration "
                + "WHERE UserName=?";

        try (
                Connection cn = DBUtils.getConnection();
                PreparedStatement ps = cn.prepareStatement(sql)
        ) {
            ps.setString(1, userName);

            return ps.executeUpdate() > 0;
        }
    }
}