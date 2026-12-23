import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Lesson4 {

	public static void main(String[] args) {
		// データベース接続情報
		String url = "jdbc:mysql://localhost:3306/book";
		String username = "root"; // ユーザー名
		String password = "pass"; // パスワード

		// 入力の準備
		Scanner scan = new Scanner(System.in);
		try  {
			// ユーザー入力
			System.out.print("最低金額を入力してください：");
			int lowPrice = scan.nextInt();
			System.out.print("最高金額を入力してください：");
			int highPrice = scan.nextInt();

			// データベース接続とクエリ実行
			String sql = "SELECT title, publish, price FROM books WHERE price >= ? AND price <= ? ORDER BY price asc";
			try (Connection con = DriverManager.getConnection(url, username, password);
					PreparedStatement st = con.prepareStatement(sql)) {
				// パラメータ設定
				st.setInt(1, lowPrice);
				st.setInt(2, highPrice);

				// クエリ実行と結果処理
				ResultSet rs = st.executeQuery();
					while (rs.next()) {
						System.out.println(rs.getString("title") + "\t"
											+ rs.getString("publish") + "\t"
											+ rs.getInt("price"));
					}
				
			}
		} catch (Exception e) {
			// エラー表示
			System.out.println("エラー: " + e.getMessage());
			e.printStackTrace();
		}
	}
}
