import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AuthorDAO {
	// インスタンス化を防ぐため、コンストラクタをprivateで定義
	private AuthorDAO() {
	}

	public static String[] getAuthorById(String inputAuthorId) {
		String[] authorData = new String[3];
		String sql = "SELECT author_id, name, name_kana FROM author WHERE author_id = ?";

		try (Connection conn = DatabaseConnectionProvider.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setString(1, inputAuthorId);

			try (ResultSet rs = pstmt.executeQuery()) {
				if (rs.next()) {
					authorData[0] = rs.getString("author_id");
					authorData[1] = rs.getString("name");
					authorData[2] = rs.getString("name_kana");
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
			System.err.println("SQLに関するエラーです。");
		}
		return authorData;
	}
}