package om.introduct.javacourse.interfaces.assessment;

public class Laptop implements Reservable, Fineable {
    String serialNumber;
    String model;
    int countWaiting = 0;


    Laptop() {
    }

    Laptop(String serialNumber, String model) {
        this.serialNumber = serialNumber;
        this.model = model;
    }

    @Override
    public void reserve() {
        if(countWaiting < 5){
            countWaiting++;
        } else {
            System.out.println(model + ": waiting list is full");
        }
    }

    @Override
    public int getWaitingDays() {
        return countWaiting * 2;
    }

    @Override
    public String getItemCode() {
        return "LAPTOP-" + serialNumber;
    }

    @Override
    public double calculateFine(int daysLate) {
        return daysLate * 10 + 20;
    }
}
