public class Magazine extends LibraryItem {
    private String issue;

    public Magazine(String title, String issue, int totalCopies, int checkedOut) {
        super(title, totalCopies, checkedOut);
        if (issue == null) {
            throw new NullPointerException();
        }
        this.issue = issue;
    }

    public String getIssue() {
        return issue;
    }

    public String getType() {
        return "Magazine";
    }

    public int getLoanDays() {
        return 7;
    }

    public double getDailyFine() {
        return 0.5;
    }

    @Override
    public double getLateFee(int daysLate) {
        if (daysLate <= 3) {
            return 0.0;
        }
        return (daysLate - 3) * getDailyFine();
    }

    public String toString() {
        return super.toString() + "(Issue " + issue + ")";
    }
}
