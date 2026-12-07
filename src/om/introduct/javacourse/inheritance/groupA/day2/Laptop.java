package om.introduct.javacourse.inheritance.groupA.day2;

public class Laptop extends Computer {
    boolean isTouchScreen;

    Laptop(){}
    Laptop(long id, String name, int memory, boolean isTouchScreen){
        super(id, name, memory);
        this.isTouchScreen = isTouchScreen;
    }
}
