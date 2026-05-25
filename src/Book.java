// Book.java
public class Book extends Media
        implements Borrowable {

    private String author;

    public Book(int id,
                String title,
                String author,
                boolean borrowed) {

        super(id, title, borrowed);
        this.author = author;
    }

    @Override
    public void borrowItem() {

        if (borrowed) {
            throw new ItemAlreadyBorrowedException(
                    "Book is already borrowed!"
            );
        }

        borrowed = true;
    }

    @Override
    public void returnItem() {
        borrowed = false;
    }

    @Override
    public String getDetails() {

        return "BOOK | ID: " + id +
                " | Title: " + title +
                " | Author: " + author +
                " | Borrowed: " + borrowed;
    }

    public String toFileFormat() {

        return "BOOK," + id + "," +
                title + "," +
                author + "," +
                borrowed;
    }
}
