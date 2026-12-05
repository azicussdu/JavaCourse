package om.introduct.javacourse.inheritance.groupA.tasks;

public class Phone extends Product {
    String brand;
    int memory;

    public Phone(){}

    public Phone(long id, String name, double price, String brand, int memory){
        super(id, name, price);
        this.brand = brand;
        this.memory = memory;
    }

    public Phone(long id, String name, double price){
        super(id, name, price);
    }

    @Override
    void printInfo() {
        super.printInfo();
        System.out.println("Model: " + brand);
        System.out.println("Memory: " + memory + " GB");
    }

    @Override
    double getDiscountedPrice(){
        return price * 0.95;
    }
}










