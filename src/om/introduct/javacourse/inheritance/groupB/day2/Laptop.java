package om.introduct.javacourse.inheritance.groupB.day2;

public class Laptop extends Computer {
    boolean isTouchScreen;

    public Laptop(){}
    public Laptop(long id, double price, int memory, boolean isTouchScreen) {
        super(id, price, memory);
        this.isTouchScreen = isTouchScreen;
    }

    void printInfo(){
        super.printInfo();
        System.out.println("Is it touch screen: " + isTouchScreen);
    }
}







