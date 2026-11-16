public class Book extends LibraryItem {
    private String author;

    public Book(String title, String author, int totalCopies, int checkedOut) {
        super(title, totalCopies, checkedOut);
        if (author == null) {
            throw new NullPointerException();
        }
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }

    public String getType() {
        return "book";
    }

    public int getLoanDays() {
        return 21;
    }

    public double getDailyFine() {
        return 0.25;
    }

    public String toString() {
        return super.toString() + "(by " + author + ")";
    }
}
