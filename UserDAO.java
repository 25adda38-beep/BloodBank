
package blood1;

import java.sql.*;
import java.util.*;

public class UserDAO {

    // Register new user
    public boolean register(User u) {

        String sql = "INSERT INTO bloodbank_users "
                   + "(username, password, email) "
                   + "VALUES (?, ?, ?)";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, u.getUsername());
            ps.setString(2, u.getPassword());
            ps.setString(3, u.getEmail());

            int result = ps.executeUpdate();

            return result > 0;

        } catch (SQLException e) {

            if ("23000".equals(e.getSQLState())) {
                return false;
            }

            e.printStackTrace();
            return false;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }

    // Login user
    public boolean login(String username, String password) {

        String sql = "SELECT * FROM bloodbank_users "
                   + "WHERE username = ? AND password = ?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {

                return rs.next();
            }

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }

    // Get all registered users
    public List<User> getAllUsers() {

        List<User> list = new ArrayList<User>();

        String sql = "SELECT id, username, email "
                   + "FROM bloodbank_users";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                User u = new User();

                u.setId(rs.getInt("id"));
                u.setUsername(rs.getString("username"));
                u.setEmail(rs.getString("email"));

                list.add(u);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return list;
    }
}
