package om.introduct.javacourse.interfaces.groupA;

public abstract class Product {
    long id;
    double price;

    public Product() {
    }

    public Product(long id, double price) {
        this.id = id;
        this.price = price;
    }

    abstract String getCategory();
}










