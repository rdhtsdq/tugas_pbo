/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pbo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author sectra
 */
public class Action {
  public static boolean login(String username, String password) {
        try {
            Connection conn = DB.getInstance().getConnection();

            String query = "SELECT * FROM users WHERE username = ? AND password = ?";
            PreparedStatement ps = conn.prepareStatement(query);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            return rs.next(); // true if user exists

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
  
  public static Map<String, String> getAccess(String username, String password) {
    Map<String, String> result = null;

    String query = "SELECT r.role_name, u.full_name " +
                   "FROM users u " +
                   "JOIN roles r ON u.role_id = r.id " +
                   "WHERE u.username = ? AND u.password = ?";

    try (Connection conn = DB.getInstance().getConnection();
         PreparedStatement ps = conn.prepareStatement(query)) {

        ps.setString(1, username);
        ps.setString(2, password);

        try (ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                result = new HashMap<>();
                result.put("role", rs.getString("role_name"));
                result.put("name", rs.getString("full_name"));
            }
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return result;
}
}
