public abstract class LibraryItem {
    private String title;
    private int totalCopies;
    private int checkedOut;

    public LibraryItem(String title, int totalCopies, int checkedOut) {
        if (title == null) {
            throw new NullPointerException();
        }
        if (checkedOut < 0 || checkedOut > totalCopies) {
            throw new IllegalArgumentException();
        }
        this.title = title;
        this.totalCopies = totalCopies;
        this.checkedOut = checkedOut;
    }

    public String getTitle() {
        return title;
    }

    public int getAvailable() {
        return totalCopies - checkedOut;
    }

    public abstract String getType();

    public abstract int getLoanDays();

    public abstract double getDailyFine();

    public double getLateFee(int daysLate) {
        if (daysLate <= 0) {
            return 0.0;
        }
        return daysLate * getDailyFine();
    }

    public String toString() {
        return title + ": " + getAvailable() + " of " + totalCopies + " copies available";
    }
}
