package om.introduct.javacourse.inheritance.groupB;

public class Phone extends Product{
    String model;
    int memory;

    public Phone(){}

    public Phone(long id, String name, double price, String model, int memory){
        super(id, name, price);
        this.model = model;
        this.memory = memory;
    }

    public Phone(long id, String name, double price){
        super(id, name, price);
    }

    @Override
    void printInfo() {
        super.printInfo();
        System.out.println("Model: " + model);
        System.out.println("Memory: " + memory + " GB");
    }
}










