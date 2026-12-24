import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;

public class UtilDateConverterTest {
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
		// try-with-resourcesを使用してリソースを自動的にクローズ
		try (Connection conn = DriverManager.getConnection(url, username,
				password);
				PreparedStatement pstmt = conn
						.prepareStatement("SELECT * FROM books")) {
			ResultSet rs = pstmt.executeQuery();
			// 結果を表示
			while (rs.next()) {
				// System.out.println(
				// rs.getString("author_id") + "\t"
				// + rs.getString("name") + "\t"
				// + rs.getString("name_kana"));
				// getDateメソッドを使用しデータを取得
				java.sql.Date unConvertDate = rs.getDate("publish_date");
				// java.sql.Dateからjava.util.Dateに変換
				java.util.Date convertDate = new java.util.Date(
						unConvertDate.getTime());
				//書式指定
				SimpleDateFormat sdf = new SimpleDateFormat("yyyy年MM月dd日");
				// Date型を文字列変換
				String dateStr = sdf.format(convertDate);
				System.out.println(dateStr);
			}
		} catch (SQLException e) {
			e.printStackTrace();
			System.err.println("SQLに関するエラーです。");
		}
		// try-with-resourcesにより自動的にクローズされる
	}
}