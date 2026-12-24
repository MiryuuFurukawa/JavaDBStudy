import java.util.Scanner;

public class Application {
	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			System.out.print("author_idを入力してください：");
			String inputAuthorId = scanner.nextLine();

			AuthorDTO authorData = AuthorDAO.getAuthorById(inputAuthorId);

			if (authorData != null) {
				System.out.print(authorData.getAuthorId() + "\t");
				System.out.print(authorData.getName() + "\t");
				System.out.println(authorData.getNameKana());
			} else {
				System.out.println("該当する著者がいません。");
			}
		}
	}
}
