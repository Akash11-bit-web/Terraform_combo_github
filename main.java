
import java.sql.*;

public class Main {
    public static void main(String[] args) throws Exception {
        String username = args[0];

        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/test", "root", "password"
        );

        Statement stmt = con.createStatement();

        String query = "SELECT * FROM users WHERE name = '" + username + "'";

        stmt.executeQuery(query);
    }
}
