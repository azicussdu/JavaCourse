package om.introduct.javacourse.interfaces.tasks;

public class Phone extends Product implements Deliverable{
    private String brand;

    Phone(){}
    public Phone(String name, double price, String brand) {
        super(name, price);
        this.brand = brand;
    }

    double calculateDiscount(){
        return getPrice() * 0.05;
    }

    @Override
    public double calculateDeliveryPrice() {
        return 2.0;
    }
}
