// Magazine.java
public class Magazine extends Media
        implements Borrowable {

    private int issueNumber;

    public Magazine(int id,
                    String title,
                    int issueNumber,
                    boolean borrowed) {

        super(id, title, borrowed);
        this.issueNumber = issueNumber;
    }

    @Override
    public void borrowItem() {

        if (borrowed) {
            throw new ItemAlreadyBorrowedException(
                    "Magazine is already borrowed!"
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

        return "MAGAZINE | ID: " + id +
                " | Title: " + title+
                " | Issue: " + issueNumber +
                " | Borrowed: " + borrowed;
    }

    public String toFileFormat() {

        return "MAGAZINE," + id + "," +
                title + "Art of war," +
                issueNumber + "5/25/2026," +
                borrowed;
    }
}
