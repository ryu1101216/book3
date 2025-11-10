import java.util.ArrayList;
import java.util.Scanner;

// Bookクラス
class Book {
    private String title;
    private String author;

    // コンストラクタ
    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    // タイトルを取得するメソッド
    public String getTitle() {
        return title;
    }

    // 著者を取得するメソッド
    public String getAuthor() {
        return author;
    }
}

// Libraryクラス
public class Sample5 {
    private ArrayList<Book> books;

    // コンストラクタ
    public Sample5() {
        books = new ArrayList<>();
    }

    // 図書を追加するメソッド
    public void addBook(Book book) {
        books.add(book);
        System.out.println("図書「" + book.getTitle() + "」を追加しました。");
    }

    // タイトルで図書を削除するメソッド
    public void removeBook(String title) {
        boolean removed = false;
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getTitle().equalsIgnoreCase(title)) {
                books.remove(i);
                System.out.println("図書「" + title + "」を削除しました。");
                removed = true;
                break;
            }
        }
        if (!removed) {
            System.out.println("図書「" + title + "」が見つかりませんでした。");
        }
    }

    // すべての図書を一覧表示するメソッド
    public void listBooks() {
        if (books.isEmpty()) {
            System.out.println("図書がありません。");
        } else {
            System.out.println("\n--- 図書一覧 ---");
            for (Book book : books) {
                System.out.println("タイトル: " + book.getTitle() + ", 著者: " + book.getAuthor());
            }
        }
    }

    // メインメソッド
    public static void main(String[] args) {
    	Sample5 library = new Sample5();
        Scanner scanner = new Scanner(System.in);
        int choice;

         while (true){
            System.out.println("\n--- 図書管理システム ---");
            System.out.println("1. 図書を追加");
            System.out.println("2. 図書を削除");
            System.out.println("3. 図書を一覧表示");
            System.out.println("4. 終了");
            System.out.print("選択: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // 改行を消費

            if (choice == 1) {
                System.out.print("図書のタイトルを入力してください: ");
                String title = scanner.nextLine();
                System.out.print("著者を入力してください: ");
                String author = scanner.nextLine();
                Book book = new Book(title, author);
                library.addBook(book);
            } else if (choice == 2) {
                System.out.print("削除する図書のタイトルを入力してください: ");
                String title = scanner.nextLine();
                library.removeBook(title);
            } else if (choice == 3) {
                library.listBooks();
            } else if (choice == 4) {
                System.out.println("プログラムを終了します。");
                break;
            } else {
                System.out.println("無効な選択です。再度選んでください。");
            }
        }

        scanner.close();
    }
}