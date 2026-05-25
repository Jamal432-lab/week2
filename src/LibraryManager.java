// LibraryManager.java
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class LibraryManager {

    private List<Media> inventory = new ArrayList<>();

    private final String FILE_NAME = "inventory.txt";

    public List<Media> getInventory() {
        return inventory;
    }

    // Load inventory
    public void loadInventory() {

        File file = new File(FILE_NAME);

        try {

            // Create file if missing
            if (!file.exists()) {
                file.createNewFile();
                System.out.println(
                        "inventory.txt created automatically."
                );
            }

            BufferedReader reader =
                    new BufferedReader(
                            new FileReader(file)
                    );

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                if (data[0].equals("BOOK")) {

                    inventory.add(
                            new Book(
                                    Integer.parseInt(data[1]),
                                    data[2],
                                    data[3],
                                    Boolean.parseBoolean(data[4])
                            )
                    );

                } else if (data[0].equals("MAGAZINE")) {

                    inventory.add(
                            new Magazine(
                                    Integer.parseInt(data[1]),
                                    data[2],
                                    Integer.parseInt(data[3]),
                                    Boolean.parseBoolean(data[4])
                            )
                    );
                }
            }

            reader.close();

        } catch (IOException e) {

            System.out.println(
                    "Error loading inventory: "
                            + e.getMessage()
            );
        }
    }

    // Save inventory
    public void saveInventory() {

        try {

            BufferedWriter writer =
                    new BufferedWriter(
                            new FileWriter(FILE_NAME)
                    );

            for (Media media : inventory) {

                if (media instanceof Book) {

                    writer.write(
                            ((Book) media).toFileFormat()
                    );

                } else if (media instanceof Magazine) {

                    writer.write(
                            ((Magazine) media).toFileFormat()
                    );
                }

                writer.newLine();
            }

            writer.close();

            System.out.println("Inventory saved.");

        } catch (IOException e) {

            System.out.println(
                    "Error saving inventory: "
                            + e.getMessage()
            );
        }
    }
}
