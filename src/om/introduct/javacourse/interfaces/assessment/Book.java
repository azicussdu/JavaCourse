package om.introduct.javacourse.interfaces.assessment;

public class Book extends LibraryItem implements Reservable {
    int pages;
    int countWaiting = 0;

    Book() {
    }

    @Override
    String getType() {
        return "Book";
    }

    @Override
    int getLoanDays() {
        if(pages > 500){
            return 28;
        } else {
            return 21;
        }
    }

    Book(String id, String title, int pages) {
        super(id, title);
        this.pages = pages;
    }

    @Override
    public void reserve() {
        if(countWaiting < 5){
            countWaiting++;
        } else {
            System.out.println(title + ": waiting list is full");
        }
    }

    @Override
    public int getWaitingDays() {
        return countWaiting * getLoanDays();
    }

    @Override
    public double calculateFine(int daysLate) {
        return daysLate * 1.0;
    }
}
