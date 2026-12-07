package om.introduct.javacourse.abstraction.groupA;

public class Laptop extends Product {
    String processor;
    int ram;

    public Laptop(){}

    public Laptop(long id, String name, double price, String processor, int ram){
        this.id = id;
        this.name = name;
        this.price = price;
        this.processor = processor;
        this.ram = ram;
    }

    @Override
    double getDiscountedPrice() {
        return price * 0.95;
    }
}








