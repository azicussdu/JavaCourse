package om.introduct.javacourse.classes.day1Rec;

public class Product {
    private long id;
    private String name;
    private int amount; // amount that are available for sale
    private double price; // price for each product

    public void setPrice(double price){
        if(price >= 0){
            this.price = price;
        }
    }

    public double getPrice(){
        return price;
    }

    public void setAmount(int amount){
        if(amount >= 0){
            this.amount = amount;
        }
    }

    public int getAmount(){
        return amount;
    }

    public Product(){}

    public Product(long id, String name, int amount, double price){
        this.id = id;
        this.name = name;
        this.amount = amount;
        this.price = price;
    }

    void addAmount(int amount){
        this.amount = this.amount + amount;
    }

    void describe(){
        System.out.println("id: " + id);
        System.out.println("product name: " + name);
        System.out.println("amount available: " + amount);
        System.out.println("price for 1 piece: " + price);
        System.out.println("------------------------------");
    }
}
