import java.sql.*;

public class UserService {

    public static boolean login(String username, String password) {

        try {

            Connection conn = mysqlconnect.getConnection();

            if(conn == null) {
                System.out.println("DB BAĞLANTI YOK!");
                return false;
            }

            String sql = "SELECT * FROM users WHERE username=? AND password=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, username.trim());
            ps.setString(2, password.trim());

            ResultSet rs = ps.executeQuery();

            boolean result = rs.next();

            System.out.println("LOGIN RESULT: " + result);

            return result;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}