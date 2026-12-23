import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;


public class PreparedStatementTest {

	public static void main(String[] args) {
		// TODO 自動生成されたメソッド・スタブ
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (Exception e) {
			e.printStackTrace();
			System.err.println("ドライバが見つかりません。");
			return;
		}
		
		String url = "jdbc:mysql://localhost:3306/book";
		String username = "root";
		String password = "pass";
		
		try(Connection conn = DriverManager.getConnection(url,username,password);
				PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM author")) {
			//System.out.println("ステートメントの状態:" + conn.isClosed());
			System.out.println("ステートメントの状態:" + pstmt.isClosed());
		} catch (SQLException e) {
			e.printStackTrace();
			System.err.println("SQLに関するエラーです。");
		}
	}

}
