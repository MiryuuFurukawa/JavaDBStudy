import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Lesson2 {
	public static void main(String[] args) {
		// JDBCドライバのロード
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
			System.err.println("ドライバが見つかりません。");
			return;
		}
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("author_idを入力してください");
		
		String input_author_id = scan.nextLine();
		
		// データベース接続情報
		String url = "jdbc:mysql://localhost:3306/book";
		String username = "root"; // ユーザー名
		String password = "pass"; // パスワード
		String sql = "SELECT * FROM author where author_id = '" + input_author_id +"'";
		// try-with-resources構文でリソースを自動的にクローズ
		try (Connection conn = DriverManager.getConnection(url, username, password);
				PreparedStatement pstmt = conn.prepareStatement(sql);
				ResultSet rs = pstmt.executeQuery()) {
			// System.out.println("ステートメントの状態:" + pstmt.isClosed());
			// 結果を表示
			if(rs.next()) {
				System.out.println(rs.getString("author_id")
									+rs.getString("name")
									+rs.getString("name_kana"));
			}else {
				System.out.println("未登録です");
			}
		} catch (SQLException e) {
			e.printStackTrace();
			System.err.println("SQLに関するエラーです。");
		}
		// try-with-resourcesによりconn, pstmt, rsは自動的にクローズされる
	}
}