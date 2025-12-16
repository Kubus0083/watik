package Prak;

import java.sql.*;


public class Model {


    String url = "jdbc:mysql://localhost:3306/4tf_users";


    public Model() {
        walidujBaze();
    }
    public boolean walidujBaze(){
        try {
            DriverManager.getConnection(url, "root", "");
        } catch (SQLException e) {
            return false;
        }
        return true;
    }


    public boolean walidujLogowanie(String user, String pass) {
        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";


        try (Connection conn = DriverManager.getConnection(url, "root", "");
             PreparedStatement ps = conn.prepareStatement(sql)) {


            ps.setString(1, user);
            ps.setString(2, pass);


            ResultSet rs = ps.executeQuery();
            return rs.next();


        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
