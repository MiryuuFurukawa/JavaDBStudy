import java.util.Scanner;

public class Application {
	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		System.out.print("author_idを入力してください：");
		String inputAuthorId = scanner.nextLine();

		String[] authorData = AuthorDAO.getAuthorById(inputAuthorId);

		System.out.print(authorData[0] + "\t");
		System.out.print(authorData[1] + "\t");
		System.out.println(authorData[2]);
	}
}
