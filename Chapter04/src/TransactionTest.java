import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class TransactionTest {
	public static void main(String[] args) {
		// JDBCドライバのロード
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
			System.err.println("ドライバが見つかりません。");
			return;
		}
		// データベースの情報
		String url = "jdbc:mysql://localhost:3306/book";
		String username = "root"; // ユーザー名
		String password = "pass"; // パスワード
		// 登録する製品（主キー違反含む）
		String[][] products = {
				{ "DE00000002", "電子辞書", "2500" },
				{ "IS00000001", "長椅子", "1500" },
				{ "MA00000002", "滑らかマウス", "1200" }
		};
		// クエリの準備
		String sql = "INSERT INTO product VALUES(?,?,?)";
		try (Connection conn = DriverManager.getConnection(url, username,
				password);
				PreparedStatement pstmt = conn.prepareStatement(sql)) {
			try {
				// 自動コミットをオフ
				conn.setAutoCommit(false);
				int sum = 0;
				for (String[] product : products) {
					// パラメータを設定
					pstmt.setString(1, product[0]);
					pstmt.setString(2, product[1]);
					pstmt.setInt(3, Integer.parseInt(product[2]));
					// クエリ実行
					sum += pstmt.executeUpdate();
				}
				// コミット
				conn.commit();
				System.out.println(sum + "件、登録しました。");
			} catch (SQLException e) {
				e.printStackTrace();
				System.err.println("登録に失敗しました。");
				conn.rollback();
			}
		} catch (SQLException e) {
			e.printStackTrace();
			System.err.println("接続に失敗しました。");
		}
	}

}
