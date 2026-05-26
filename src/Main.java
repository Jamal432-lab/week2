// Main.java
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        LibraryManager manager =
                new LibraryManager();

        // Load inventory file
        manager.loadInventory();

        Scanner scanner =
                new Scanner(System.in);

        boolean running = true;

        while (running) {

            System.out.println("\n===== LIBRARY MENU =====");
            System.out.println("1. View Inventory");
            System.out.println("2. Add Book");
            System.out.println("3. Borrow Item");
            System.out.println("4. Return Item");
            System.out.println("5. Exit");

            System.out.print("Choose option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                // VIEW INVENTORY
                case 1:

                    if (manager.getInventory().isEmpty()) {

                        System.out.println(
                                "Inventory is empty."
                        );

                    } else {

                        for (Media media :
                                manager.getInventory()) {

                            System.out.println(
                                    media.getDetails()
                            );
                        }
                    }

                    break;

                // ADD BOOK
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

                // BORROW ITEM
                case 3:

                    System.out.print(
                            "Enter item ID: "
                    );

                    int borrowId =
                            scanner.nextInt();

                    scanner.nextLine();

                    System.out.print(
                            "Enter item title: "
                    );

                    String borrowTitle =
                            scanner.nextLine();

                    boolean borrowFound =
                            false;

                    for (Media media :
                            manager.getInventory()) {

                        if (media.getId() == borrowId &&
                                media.getTitle()
                                        .equalsIgnoreCase(
                                                borrowTitle
                                        ) &&
                                media instanceof Borrowable) {

                            borrowFound = true;

                            try {

                                ((Borrowable) media)
                                        .borrowItem();

                                System.out.println(
                                        "Item borrowed successfully."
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

                    if (!borrowFound) {

                        System.out.println(
                                "Item not found."
                        );
                    }

                    break;

                // RETURN ITEM
                case 4:

                    System.out.print(
                            "Enter item ID: "
                    );

                    int returnId =
                            scanner.nextInt();

                    scanner.nextLine();

                    System.out.print(
                            "Enter item title: "
                    );

                    String returnTitle =
                            scanner.nextLine();

                    boolean returnFound =
                            false;

                    for (Media media :
                            manager.getInventory()) {

                        if (media.getId() == returnId &&
                                media.getTitle()
                                        .equalsIgnoreCase(
                                                returnTitle
                                        ) &&
                                media instanceof Borrowable) {

                            returnFound = true;

                            ((Borrowable) media)
                                    .returnItem();

                            System.out.println(
                                    "Item returned successfully."
                            );
                        }
                    }

                    if (!returnFound) {

                        System.out.println(
                                "Item not found."
                        );
                    }

                    break;

                // EXIT
                case 5:

                    manager.saveInventory();

                    running = false;

                    System.out.println(
                            "Inventory saved."
                    );

                    System.out.println(
                            "Exiting program..."
                    );

                    break;

                // INVALID OPTION
                default:

                    System.out.println(
                            "Invalid option."
                    );
            }
        }

        scanner.close();
    }
}
