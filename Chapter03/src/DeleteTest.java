import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DeleteTest {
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
		int ret = -1;
		// SQL文を用意
		// String sql = "UPDATE author SET "
		// + "name = '北見竜二' WHERE author_id = 'K0002'";
		String sql = "DELETE FROM author WHERE author_id = 'Y0001'";
		// try-with-resources構文でリソースを自動的にクローズ
		try (Connection conn = DriverManager.getConnection(url, username, password);
				PreparedStatement pstmt = conn.prepareStatement(sql)) {
			// SQL文を実行
			ret = pstmt.executeUpdate();
			// System.out.println(ret + "件、更新しました。");
			System.out.println(ret + "件、削除しました。");
		} catch (SQLException e) {
			e.printStackTrace();
			System.err.println("SQLに関するエラーです。");
		}
		// try-with-resourcesによりconnとpstmtは自動的にクローズされる
	}
}