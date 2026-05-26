// Media.java
public abstract class Media {

    protected int id;
    protected String title;
    protected boolean borrowed;

    public Media(int id,
                 String title,
                 boolean borrowed) {

        this.id = id;
        this.title = title;
        this.borrowed = borrowed;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isBorrowed() {
        return borrowed;
    }

    // Abstract method
    public abstract String getDetails();
}