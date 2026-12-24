public class Application {
    public static void main(String[] args) {
//        // 入力準備
	        Scanner scanner = new Scanner(System.in);
	        System.out.print("author_idを入力してください：");
	        String inputAuthorId = scanner.nextLine();

			//入力値からAuthorDAOのメソッドを実行
			AuthorDAO authorData = AuthorDAO.getAuthorById(inputAuthorId);
	        // 取得した値を表示
				System.out.print(authorData.getAuthorId() + "\t");
				System.out.print(authorData.getName() + "\t");
				System.out.println(authorData.getNameKana());
	        // System.out.print(authorData[0] + "\t");
	        // System.out.print(authorData[1] + "\t");
	        // System.out.println(authorData[2]);
    }
}
