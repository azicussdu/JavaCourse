package om.introduct.javacourse.abstraction.groupA;

public abstract class Product {
    long id;
    String name;
    double price;

    public Product() {}

    public Product(long id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    abstract double getDiscountedPrice();

    void printInfo() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Price: " + price);
    }
}
