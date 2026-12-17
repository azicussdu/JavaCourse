package om.introduct.javacourse.interfaces.assessment;

public class Textbook extends Book{
    String subject;

    Textbook() {
    }

    Textbook(String id, String title, int pages, String subject) {
        super(id, title, pages);
        this.subject = subject;
    }

    @Override
    String getType() {
        return "Textbook";
    }

    @Override
    int getLoanDays() {
        return super.getLoanDays() + 30;
    }

    @Override
    public double calculateFine(int daysLate) {
        return super.calculateFine(daysLate) + 5;
    }
}
