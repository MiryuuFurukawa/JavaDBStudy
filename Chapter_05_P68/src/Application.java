public class Application {
    public static void main(String[] args) {
//        // 入力準備
	        Scanner scanner = new Scanner(System.in);
	        System.out.print("author_idを入力してください：");
	        String inputAuthorId = scanner.nextLine();
	        // パラメータを含む動的SQL文を用意
	        // String sql = "SELECT * FROM author WHERE author_id = ?";
	        // try-with-resourcesでリソースを自動的にクローズ
	        // try (Connection conn = DatabaseConnectionProvider.getConnection();
	                // PreparedStatement pstmt = conn.prepareStatement(sql)) {
                     // パラメータを設定
	            // pstmt.setString(1, inputAuthorId);
	            // SQL文を実行して結果を取得
	            // ResultSet rs = pstmt.executeQuery();
	            // 結果を表示
	            // while (rs.next()) {
	                // System.out.println(
	                        // rs.getString("author_id") + "\t" +
	                                // rs.getString("name") + "\t" +
	                                // rs.getString("name_kana"));
	            // }
	            // try-with-resourcesによりrsは自動的にクローズされる
	        // } catch (SQLException e) {
	            // e.printStackTrace();
	            // System.err.println("SQLに関するエラーです。");
	        // }
	        // try-with-resourcesによりconn, pstmtは自動的にクローズされる
	        // 入力値からAuthorDAOメソッドを実行
	        String[] authorData = AuthorDAO.getAuthorById(inputAuthorId);
	        // 取得した値を表示
	        System.out.print(authorData[0] + "\t");
	        System.out.print(authorData[1] + "\t");
	        System.out.println(authorData[2]);
    }
}
