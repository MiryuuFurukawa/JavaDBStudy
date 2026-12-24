import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnectionProvider implements DatabaseConfig{
        // インスタンス化を防ぐため、コンストラクタをprivateで定義
        private DatabaseConnectionProvider(){};

    public static Connection getConnection() throws SQLException {
        // JDBCドライバのロード
        try {
            Class.forName(DRIVER);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            System.err.println("ドライバが見つかりません。");
            return null;
        }
        // データベース接続情報
        // String url = "jdbc:mysql://localhost:3306/book";
        // String user = "root";//ユーザー名
        // String password = "pass";//パスワード
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
