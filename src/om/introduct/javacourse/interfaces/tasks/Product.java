package om.introduct.javacourse.interfaces.tasks;

public abstract class Product implements Sellable {
    private String name;
    private double price;

    public double getPrice(){
        return price;
    }

    Product(){}
    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public double getFinalPrice(){
        return price - calculateDiscount();
    }

    abstract double calculateDiscount();
}
