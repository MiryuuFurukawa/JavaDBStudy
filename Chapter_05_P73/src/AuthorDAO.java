import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AuthorDAO {
    // インスタンス化を防ぐため、コンストラクタをprivateで定義
    private AuthorDAO(){};

    public static String[] getAuthorById(String inputAuthorId) {
        
        //String[] authorData = new Strin[3];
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
            ResultSet rs = pstmt.executeQuery();
                // 結果を表示
            while (rs.next()) {
	                // authorData[0] = rs.getString("author_id");
	                // authorData[1] = rs.getString("name");
	                // authorData[2] = rs.getString("name_kana");
                    authorData = new AuthorDTO(
                        rs.getString("author_id"),
                        rs.getString("name"),
                        rs.getString("name_kana"));
	            
	        } catch (SQLException e) {
	            e.printStackTrace();
	            System.err.println("SQLに関するエラーです。");
	        }
	        return authorData;
	    }
	}

}