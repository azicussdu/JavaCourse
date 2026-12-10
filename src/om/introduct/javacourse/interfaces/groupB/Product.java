package om.introduct.javacourse.interfaces.groupB;

public abstract class Product {
    String name;
    double price;

    public Product(){}
    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    void printInfo(){
        System.out.println(getCategory() + " " + name + " " + price);
    }

    abstract String getCategory();
}









