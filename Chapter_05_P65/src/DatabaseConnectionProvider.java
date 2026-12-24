import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnectionProvider {
	    // インスタンス化を防ぐため、コンストラクタをprivateで定義
	    private DatabaseConnectionProvider() {}
	
	    public static Connection getConnection() throws SQLException {
	        // JDBCドライバのロード
	        try {
	            Class.forName("com.mysql.cj.jdbc.Driver");
	        } catch (ClassNotFoundException e) {
	            e.printStackTrace();
                System.err.println("ドライバが見つかりません。");
	            return null;
	        }
	        // データベース接続情報
	        String url = "jdbc:mysql://localhost:3306/book";
	        String username = "root"; // ユーザー名
	        String password = "pass"; // パスワード
	        return DriverManager.getConnection(url, username, password);
	    }
	}