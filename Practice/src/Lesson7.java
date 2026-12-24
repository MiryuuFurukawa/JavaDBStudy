import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Lesson7 {
	public static void main(String args[]) {
		Scanner scan = new Scanner(System.in);
		System.out.print("送金者のuser_idを入力してください：");
		String fromUserId = scan.nextLine();
		System.out.print("送金先のuser_idを入力してください：");
		String toUserId = scan.nextLine();
		System.out.print("入金額を入力してください；");
		int amount = scan.nextInt();
		transferFunds(fromUserId, toUserId, amount);
	}

	public static void transferFunds(String fromUserId, String toUserId,
			int amount) {
		String dbUrl = "jdbc:mysql://localhost:3306/book";
		String dbUser = "root";
		String dbPass = "pass";

		// try-with-resourcesでリソースを管理
		try (Connection conn = DriverManager.getConnection(dbUrl, dbUser,
				dbPass)) {
			try {
				// 自動コミットを無効にする
				conn.setAutoCommit(false);

				// 送金元の口座から金額を減らすSQL
				String withdrawSQL = "UPDATE user SET balance = balance - ? WHERE id = ?";
				// 残高を確認するSQL
				String checkBalanceSQL = "SELECT balance FROM user WHERE id = ?";
				// 送金先の口座に金額を加えるSQL
				String depositSQL = "UPDATE user SET balance = balance + ? WHERE id = ?";

				// 送金元が存在するか確認し、存在しなければ例外をスロー
				try (PreparedStatement withdrawStmt = conn
						.prepareStatement(withdrawSQL)) {
					withdrawStmt.setDouble(1, amount);
					withdrawStmt.setString(2, fromUserId);
					int rowsAffectedWithdraw = withdrawStmt.executeUpdate();
					if (rowsAffectedWithdraw == 0) {
						throw new SQLException("残高不足または、ユーザーが存在しません");
					}
				}

				// 残高を確認し、0円未満の場合は例外をスロー
				try (PreparedStatement checkBalanceStmt = conn
						.prepareStatement(checkBalanceSQL)) {
					checkBalanceStmt.setString(1, fromUserId);
					try (ResultSet rs = checkBalanceStmt.executeQuery()) {
						if (rs.next()) {
							double updatedBalance = rs.getDouble("balance");
							if (updatedBalance < 0) {
								throw new SQLException("残高不足または、ユーザーが存在しません");
							}
						}
					}
				}

				// 送金先が存在するか確認し、存在しなければ例外をスロー
				try (PreparedStatement depositStmt = conn
						.prepareStatement(depositSQL)) {
					depositStmt.setDouble(1, amount);
					depositStmt.setString(2, toUserId);
					int rowsAffectedDeposit = depositStmt.executeUpdate();
					if (rowsAffectedDeposit == 0) {
						throw new SQLException("送金先ユーザーが存在しません。");
					}
				}

				// トランザクションをコミット
				conn.commit();
				System.out.println("入金完了しました");

			} catch (SQLException e) {
				conn.rollback();
				e.printStackTrace();
			}
		} catch (SQLException e) {
			System.out.println("接続に失敗しました。");
		}
	}
}
