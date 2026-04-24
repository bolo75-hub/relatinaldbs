package relationaldbs.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBHelper {
    private final static String postgresqlUrl = "jdbc:postgresql://localhost:5432/test";

    private final static String username = "postgres";
    // The password required to connect
    private final static String password = "Admin";

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(postgresqlUrl, username, password);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
