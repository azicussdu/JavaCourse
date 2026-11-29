package om.introduct.javacourse.inheritance.groupB;

public class Product {
    long id;
    String name;
    double price;

    public Product() {
        System.out.println("Product() was called");
    }

    public Product(long id, String name, double price) {
        System.out.println("Product(id, name, price) was called");
        this.id = id;
        this.name = name;
        this.price = price;
    }

    void printInfo() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Price: " + price);
    }
}
