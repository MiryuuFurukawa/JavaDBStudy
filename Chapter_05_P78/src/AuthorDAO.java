import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AuthorDAO {
    public static AuthorDTO getAuthorById(String inputAuthorId) {
        // 変数宣言
        AuthorDTO authorData = null;
        // パラメータを含む動的SQL文を用意
        String sql = "SELECT * FROM author WHERE author_id = ?";
        // try-with-resourcesでリソースを自動的にクローズ
        try (Connection conn = DatabaseConnectionProvider.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            // パラメータを設定
            pstmt.setString(1, inputAuthorId);
            // SQL文を実行して結果を取得
            try (ResultSet rs = pstmt.executeQuery()) {
                // 結果を表示
                while (rs.next()) {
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

    public static AuthorDTOList getAllAuthors() {
        AuthorDTOList authors = new AuthorDTOList();
        // 全件取得用SQL文を用意
        String sql = "SELECT * FROM author";
        // try-with-resourcesでリソースを自動的にクローズ
        try (Connection conn = DatabaseConnectionProvider.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql);
                ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                AuthorDTO author = new AuthorDTO(
                        rs.getString("author_id"),
                        rs.getString("name"),
                        rs.getString("name_kana"));
                authors.add(author);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            System.err.println("SQLに関するエラーです。");
        }
        return authors;
    }
}