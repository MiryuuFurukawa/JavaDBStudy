import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnectionProvider implements DatabaseConfig{
    public static Connection getConnection() throws SQLException {
        // JDBCドライバのロード
        try {
            Class.forName(DRIVER);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            System.err.println("ドライバが見つかりません。");
            return null;
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
