package om.introduct.javacourse.collections.arraylist.tasks;

public class Product {
    Long id;
    String name;
    int amount;
    double price;

    public Product(){}
    public Product(Long id, double price, int amount, String name) {
        this.price = price;
        this.amount = amount;
        this.name = name;
        this.id = id;
    }
}
