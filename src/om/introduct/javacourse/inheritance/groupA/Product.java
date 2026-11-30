package om.introduct.javacourse.inheritance.groupA;

public class Product {
    long id;
    String name;
    double price;

    void setId(long id){
        this.id = id;
    }

    public Product() {
        System.out.println("we called Product()");
    }

    public Product(long id, String name, double price) {
        System.out.println("we called Product(id, name, price)");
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
