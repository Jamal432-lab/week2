// Main.java
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        LibraryManager manager =
                new LibraryManager();

        manager.loadInventory();

        Scanner scanner =
                new Scanner(System.in);

        boolean running = true;

        while (running) {

            System.out.println("\n===== LIBRARY MENU =====");
            System.out.println("1. View Inventory");
            System.out.println("2. Add Book");
            System.out.println("3. Borrow Book");
            System.out.println("4. Return Book");
            System.out.println("5. Exit");

            System.out.print("Choose option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:

                    for (Media media :
                            manager.getInventory()) {

                        System.out.println(
                                media.getDetails()
                        );
                    }

                    break;

                case 2:

                    System.out.print("Enter ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter title: ");
                    String title = scanner.nextLine();

                    System.out.print("Enter author: ");
                    String author = scanner.nextLine();

                    Book newBook =
                            new Book(
                                    id,
                                    title,
                                    author,
                                    false
                            );

                    manager.getInventory()
                            .add(newBook);

                    System.out.println(
                            "Book added successfully."
                    );

                    break;

                case 3:

                    System.out.print(
                            "Enter book ID to borrow: "
                    );

                    int borrowId =
                            scanner.nextInt();

                    for (Media media :
                            manager.getInventory()) {

                        if (media.getId() == borrowId
                                && media instanceof Borrowable) {

                            try {

                                ((Borrowable) media)
                                        .borrowItem();

                                System.out.println(
                                        "Item borrowed."
                                );

                            } catch (
                                    ItemAlreadyBorrowedException e
                            ) {

                                System.out.println(
                                        e.getMessage()
                                );
                            }
                        }
                    }

                    break;

                case 4:

                    System.out.print(
                            "Enter book ID to return: "
                    );

                    int returnId =
                            scanner.nextInt();

                    for (Media media :
                            manager.getInventory()) {

                        if (media.getId() == returnId
                                && media instanceof Borrowable) {

                            ((Borrowable) media)
                                    .returnItem();

                            System.out.println(
                                    "Item returned."
                            );
                        }
                    }

                    break;

                case 5:

                    manager.saveInventory();

                    running = false;

                    System.out.println(
                            "Exiting program..."
                    );

                    break;

                default:

                    System.out.println(
                            "Invalid option."
                    );
            }
        }

        scanner.close();
    }
}