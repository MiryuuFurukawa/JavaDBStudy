import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Lesson3 {

	public static void main(String[] args) {
		// データベース接続情報
		String url = "jdbc:mysql://localhost:3306/book";
		String username = "root"; // ユーザー名
		String password = "pass"; // パスワード

		//入力準備
		Scanner scan = new Scanner(System.in);

		try {
			while (true) {
				System.out.print("1)author\t2)category\t3)books\t9)終了: ");
				int menu = 0;

				try {
					menu = scan.nextInt();
				} catch (InputMismatchException e) {
					scan.next();
					System.out.println("正しく入力してください。");
					continue;
				}

				if (menu == 9) {
					break;
				}

				String table = "";
				switch (menu) {
				case 1:
					table = "author";
					break;
				case 2:
					table = "category";
					break;
				case 3:
					table = "books";
					break;
				default:
					System.out.println("正しく入力してください。");
					continue;
				}

				// データベース処理
				try (Connection con = DriverManager.getConnection(url, username, password);
						PreparedStatement pst = con.prepareStatement("SELECT * FROM " + table);
						ResultSet rs = pst.executeQuery()) {
					ResultSetMetaData meta = rs.getMetaData();
					// 結果を表示
					while (rs.next()) {
						//						if(table.equals("author")) {
						//							System.out.println(rs.getString("author_id") + "\t"
						//												+ rs.getString("name") + "\t"
						//												+ rs.getString("name_kana"));
						//						
						//						}else if(table.equals("category")) {
						//							System.out.println(rs.getString("category_id") + "\t"
						//									+ rs.getString("category_name"));
						//						
						//						}else if(table.equals("books")) {
						//							System.out.println(rs.getString("isbn") + "\t"
						//									+ rs.getString("title") + "\t"
						//									+ rs.getString("price") + "\t"
						//									+ rs.getString("publish") + "\t"
						//									+ rs.getString("publish_date") + "\t"
						//									+ rs.getString("category_id"));
						//						}

						StringBuilder ret = new StringBuilder();
						for (int i = 1; i <= meta.getColumnCount(); i++) {
							ret.append(rs.getString(meta.getColumnName(i))).append(",");
						}
						// 最後のカンマを削除
						if (ret.length() > 0 && ret.charAt(ret.length() - 1) == ',') {
							ret.deleteCharAt(ret.length() - 1);
						}
						System.out.println(ret);
					}
				} catch (SQLException e) {
					// SQL例外の状態を出力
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
