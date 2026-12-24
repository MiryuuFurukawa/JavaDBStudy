import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.util.Scanner;

public class Lesson6 {

	public static void main(String[] args) {
		String url = "jdbc:mysql://localhost:3306/book";
		String username = "root";
		String password = "pass";

		Scanner scan = new Scanner(System.in);

		try {
			System.out.print("userIdを入力してください: ");
			String userId = scan.next();
			System.out.print("f_nameを入力してください: ");
			String f_name = scan.next();
			System.out.print("l_nameを入力してください: ");
			String l_name = scan.next();
			System.out.print("f_name_kanaを入力してください: ");
			String f_name_kana = scan.next();
			System.out.print("l_name_kanaを入力してください: ");
			String l_name_kana = scan.next();
			System.out.print("prefectureを入力してください: ");
			String prefecture = scan.next();
			System.out.print("cityを入力してください: ");
			String city = scan.next();
			System.out.print("addressを入力してください: ");
			String address = scan.next();
			System.out.print("telを入力してください: ");
			String tel = scan.next();
			System.out.print("emailを入力してください: ");
			String email = scan.next();

			try (
					Connection con = DriverManager.getConnection(url, username,
							password);
					PreparedStatement pstSelect = con.prepareStatement(
							"SELECT * FROM users WHERE user_id = ?");
					PreparedStatement pstInsert = con.prepareStatement(
							"INSERT INTO users (user_id, f_name, l_name, f_name_kana, l_name_kana, prefecture, city, o_address, tel, email) "
									+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
					PreparedStatement pstUpdate = con.prepareStatement(
							"UPDATE users SET f_name = ?, l_name = ?, f_name_kana = ?, l_name_kana = ?, prefecture = ?, city = ?, o_address = ?, tel = ?, email = ? WHERE user_id = ?")) {

				pstSelect.setString(1, userId);
				try (ResultSet rs = pstSelect.executeQuery()) {
					if (rs.next()) {
						pstUpdate.setString(1, f_name);
						pstUpdate.setString(2, l_name);
						pstUpdate.setString(3, f_name_kana);
						pstUpdate.setString(4, l_name_kana);
						pstUpdate.setString(5, prefecture);
						pstUpdate.setString(6, city);
						pstUpdate.setString(7, address);
						pstUpdate.setString(8, tel);
						pstUpdate.setString(9, email);
						pstUpdate.setString(10, userId);
						int ret = pstUpdate.executeUpdate();
						if (ret > 0) {
							System.out.println("更新しました。");
						}
					} else {
						pstInsert.setString(1, userId);
						pstInsert.setString(2, f_name);
						pstInsert.setString(3, l_name);
						pstInsert.setString(4, f_name_kana);
						pstInsert.setString(5, l_name_kana);
						pstInsert.setString(6, prefecture);
						pstInsert.setString(7, city);
						pstInsert.setString(8, address);
						pstInsert.setString(9, tel);
						pstInsert.setString(10, email);
						pstInsert.executeUpdate();
						System.out.println("追加しました。");
					}
				}
			}
		} catch (Exception e) {
			System.out.println("エラー: " + e.getMessage());
			e.printStackTrace();
		} finally {
			printUsers(url, username, password);
		}
	}

	private static void printUsers(String url, String username,
			String password) {
		System.out.println("--- users 一覧 ---");
		String sql = "SELECT * FROM users";
		try (Connection con = DriverManager.getConnection(url, username,
				password);
				PreparedStatement pst = con.prepareStatement(sql);
				ResultSet rs = pst.executeQuery()) {

			ResultSetMetaData meta = rs.getMetaData();
			int colCount = meta.getColumnCount();

			while (rs.next()) {
				StringBuilder row = new StringBuilder();
				for (int i = 1; i <= colCount; i++) {
					if (i > 1) {
						row.append(",");
					}
					row.append(rs.getString(i));
				}
				System.out.println(row);
			}
		} catch (Exception e) {
			System.out.println("一覧取得エラー: " + e.getMessage());
		}
	}
}
