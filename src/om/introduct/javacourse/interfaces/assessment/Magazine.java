package om.introduct.javacourse.interfaces.assessment;

public class Magazine extends LibraryItem {
    int issueNumber;

    Magazine() {
    }

    @Override
    String getType() {
        return "Magazine";
    }

    @Override
    int getLoanDays() {
        return 7;
    }

    Magazine(String id, String title, int issueNumber) {
        super(id, title);
        this.issueNumber = issueNumber;
    }

    @Override
    public double calculateFine(int daysLate) {
        return daysLate * 0.5;
    }
}
