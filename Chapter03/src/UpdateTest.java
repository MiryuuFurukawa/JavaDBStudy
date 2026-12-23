import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UpdateTest {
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
		//SQL文を用意
		//String sql = "INSERT INTO author "
		//+ "(author_id, name, name_kana) VALUES "
		//+ "('Y0001', '山田太郎', 'ヤマダタロウ')";
		String sql = "UPDATE author SET "
				+ "name = '北見竜二' WHERE author_id = 'K0002'";
		//try-with-resourcesを使用してリソースを自動的にクローズ
		try (Connection conn = DriverManager.getConnection(url, username, password);
				PreparedStatement pstmt = conn.prepareStatement(sql)) {
			//SQL文を実行
			ret = pstmt.executeUpdate();
			//System.out.println(ret + "件、挿入しました。");
			System.out.println(ret + "件、更新しました。");
		} catch (SQLException e) {
			e.printStackTrace();
			System.err.println("SQLに関するエラーです。");
		}
		//try-with-resourcesによりconnとpstmtは自動的にクローズされる
	}
}