public class Application {
    public static void main(String[] args) {
//        // 入力準備
//        Scanner scanner = new Scanner(System.in);
//        System.out.print("author_idを入力してください：");
//        String inputAuthorId = scanner.nextLine();
//        
//        // 入力値からAuthorDAOのメソッドを実行
//        AuthorDTO authorData = AuthorDAO.getAuthorById(inputAuthorId);
//        // 取得した値を表示
//        System.out.print(authorData.getAuthorId() + "\t");
//        System.out.print(authorData.getName() + "\t");
//        System.out.println(authorData.getNameKana());
        
        // AuthorDAOのメソッドを使用し全件取得
        AuthorDTOList authorDatas = AuthorDAO.getAllAuthors();
        // 拡張for文を使用し、1レコード毎の情報を表示
        for (AuthorDTO authorData : authorDatas) {
            System.out.print(authorData.getAuthorId() + "\t");
            System.out.print(authorData.getName() + "\t");
            System.out.println(authorData.getNameKana());
        }
    }
}
