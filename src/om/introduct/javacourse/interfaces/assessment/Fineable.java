package om.introduct.javacourse.interfaces.assessment;

public interface Fineable {
    String getItemCode();
    double calculateFine(int daysLate);
}
