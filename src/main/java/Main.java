import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        LibraryInventory inventory = new LibraryInventory();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n====== LIBRARY MANAGEMENT SYSTEM ======");
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Search Book by ID");
            System.out.println("4. Update Price");
            System.out.println("5. Update Quantity");
            System.out.println("6. Delete Book");
            System.out.println("7. Search by Title");
            System.out.println("8. Total Book Count");
            System.out.println("9. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    sc.nextLine();
                    System.out.print("Title: ");
                    String title = sc.nextLine();

                    System.out.print("Author: ");
                    String author = sc.nextLine();

                    System.out.print("Price: ");
                    double price = sc.nextDouble();

                    System.out.print("Quantity: ");
                    int qty = sc.nextInt();

                    boolean added = inventory.addBook(
                            new Book(title, author, price, qty)
                    );
                    System.out.println(added ? "✅ Book Added" : "❌ Failed");
                    break;

                case 2:
                    List<Book> books = inventory.viewAllBooks();
                    books.forEach(System.out::println);
                    break;

                case 3:
                    System.out.print("Enter ID: ");
                    String id = sc.next();

                    inventory.findBookById(id)
                            .ifPresentOrElse(
                                    System.out::println,
                                    () -> System.out.println("❌ Not Found")
                            );
                    break;

                case 4:
                    System.out.print("ID: ");
                    String pid = sc.next();
                    System.out.print("New Price: ");
                    double newPrice = sc.nextDouble();

                    System.out.println(
                            inventory.updatePrice(pid, newPrice)
                                    ? "✅ Price Updated"
                                    : "❌ Failed"
                    );
                    break;

                case 5:
                    System.out.print("ID: ");
                    String qid = sc.next();
                    System.out.print("New Quantity: ");
                    int newQty = sc.nextInt();

                    System.out.println(
                            inventory.updateQuantity(qid, newQty)
                                    ? "✅ Quantity Updated"
                                    : "❌ Failed"
                    );
                    break;

                case 6:
                    System.out.print("ID: ");
                    String did = sc.next();
                    System.out.println(
                            inventory.deleteBook(did)
                                    ? "✅ Deleted"
                                    : "❌ Failed"
                    );
                    break;

                case 7:
                    sc.nextLine();
                    System.out.print("Title to search: ");
                    String key = sc.nextLine();

                    inventory.searchByTitle(key)
                            .forEach(System.out::println);
                    break;

                case 8:
                    System.out.println(
                            "Total Books: " + inventory.getBookCount()
                    );
                    break;

                case 9:
                    System.exit(0);

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}