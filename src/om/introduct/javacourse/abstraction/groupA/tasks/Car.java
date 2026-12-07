package om.introduct.javacourse.abstraction.groupA.tasks;

public class Car extends Vehicle{
    int seats;

    public Car() {}

    public Car(String plateNumber, String model, double dailyPrice, int seats) {
        super(plateNumber, model, dailyPrice);
        this.seats = seats;
    }

    double calculateRentPrice(int days){
        return dailyPrice * days;
    }
}
