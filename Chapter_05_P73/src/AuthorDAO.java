import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AuthorDAO {
	// インスタンス化を防ぐため、コンストラクタをprivateで定義
	private AuthorDAO() {
	}

	public static AuthorDTO getAuthorById(String inputAuthorId) {
		AuthorDTO authorData = null;
		String sql = "SELECT author_id, name, name_kana FROM author WHERE author_id = ?";

		try (Connection conn = DatabaseConnectionProvider.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setString(1, inputAuthorId);

			try (ResultSet rs = pstmt.executeQuery()) {
				if (rs.next()) {
					authorData = new AuthorDTO(
							rs.getString("author_id"),
							rs.getString("name"),
							rs.getString("name_kana"));
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
			System.err.println("SQLに関するエラーです。");
		}
		return authorData;
	}
}
