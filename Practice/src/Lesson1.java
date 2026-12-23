import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Lesson1 {
	public static void main(String[] args) {
		// JDBCドライバのロード
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
			System.err.println("ドライバが見つかりません。");
			return;
		}
		// データベース接続情報
		String url = "jdbc:mysql://localhost:3306/book";
		String username = "root"; // ユーザー名
		String password = "pass"; // パスワード
		String selectword = "SELECT * FROM author where author_id LIKE 's%'";
		// try-with-resources構文でリソースを自動的にクローズ
		try (Connection conn = DriverManager.getConnection(url, username, password);
				PreparedStatement pstmt = conn.prepareStatement(selectword);
				ResultSet rs = pstmt.executeQuery()) {
			// System.out.println("ステートメントの状態:" + pstmt.isClosed());
			// 結果を表示
			while (rs.next()) {
				System.out.println(
						rs.getString("author_id") + "\t"
								+ rs.getString("name") + "\t"
								+ rs.getString("name_kana"));
			}
		} catch (SQLException e) {
			e.printStackTrace();
			System.err.println("SQLに関するエラーです。");
		}
		// try-with-resourcesによりconn, pstmt, rsは自動的にクローズされる
	}
}