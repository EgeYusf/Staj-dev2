import java.sql.*;

public class mysqlconnect {

    public static Connection getConnection() {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            return DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/lojistik?useSSL=false&serverTimezone=UTC",
                    "root",
                    "1234"
            );

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}