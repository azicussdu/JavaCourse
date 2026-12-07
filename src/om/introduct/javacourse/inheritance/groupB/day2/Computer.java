package om.introduct.javacourse.inheritance.groupB.day2;

public class Computer extends Product{
    int memory;

    public Computer(){
        this.price = 2.3;
    }
    public Computer(long id, double price, int memory) {
        super(id, price);
        this.memory = memory;
    }

    void printInfo() {
        super.printInfo();
        System.out.println("Memory: " + memory);
    }
}
