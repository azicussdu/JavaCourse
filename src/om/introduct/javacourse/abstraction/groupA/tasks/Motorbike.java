package om.introduct.javacourse.abstraction.groupA.tasks;

public class Motorbike extends Vehicle{
    boolean helmetIncluded;

    public Motorbike() {}

    public Motorbike(String plateNumber, String model, double dailyPrice, boolean helmetIncluded) {
        super(plateNumber, model, dailyPrice);
        this.helmetIncluded = helmetIncluded;
    }

    double calculateRentPrice(int days){
        return dailyPrice * days + 2.0;
    }
}
