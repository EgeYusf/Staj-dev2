import java.sql.*;
public class sqlbaglantıkontrol {
    public static void main(String[] args) {
        try {
            Connection conn = mysqlconnect.getConnection();
            System.out.println("BAĞLANTI BAŞARILI ✔");
        } catch (Exception e) {
            System.out.println("BAĞLANTI HATALI ❌");
            e.printStackTrace();
        }
    }
}

