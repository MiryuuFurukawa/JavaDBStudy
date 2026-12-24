import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Lesson5 {

	public static void main(String[] args) {
		String url = "jdbc:mysql://localhost:3306/book";
		String username = "root";
		String password = "pass";

		String sql = "SELECT title, price FROM books WHERE title LIKE ?";

		try (Scanner scan = new Scanner(System.in)) {
			while (true) {
				System.out.print("キーワードを入力してください（exitで終了）：");
				String word = scan.nextLine();

				if ("exit".equalsIgnoreCase(word)) {
					break;
				}

				try (Connection con = DriverManager.getConnection(url, username, password);
						PreparedStatement pst = con.prepareStatement(sql)) {

					pst.setString(1, "%" + word + "%");

					try (ResultSet rs = pst.executeQuery()) {
						while (rs.next()) {
							System.out.println(
									rs.getString("title") + " / " + rs.getInt("price") + "円");
						}
					}
				} catch (SQLException e) {
					System.out.println("エラー: " + e.getMessage());
					e.printStackTrace();
				}
			}
		} catch (Exception e) {
			System.out.println("エラー: " + e.getMessage());
			e.printStackTrace();
		}
	}
}
