package om.introduct.javacourse.inheritance.groupB.day2;

public class Product {
    long id;
    double price;

    public Product() {}
    public Product(long id, double price) {
        this.id = id;
        this.price = price;
    }

    void printInfo() {
        System.out.println("ID: " + id);
        System.out.println("Price: " + price);
    }
}
