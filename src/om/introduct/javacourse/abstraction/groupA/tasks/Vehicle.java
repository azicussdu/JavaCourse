package om.introduct.javacourse.abstraction.groupA.tasks;

public abstract class Vehicle {
    String plateNumber;
    String model;
    double dailyPrice;

    Vehicle(){}
    Vehicle(String plateNumber, String model, double dailyPrice) {
        this.plateNumber = plateNumber;
        this.model = model;
        this.dailyPrice = dailyPrice;
    }

    abstract double calculateRentPrice(int days);

    void printInfo(){
        System.out.println(model + " with plate "+plateNumber+" costs "+dailyPrice+" OMR per day");
    }
}










