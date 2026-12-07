package om.introduct.javacourse.inheritance.groupA.day2;

public class Computer extends Product {
    int memory;

    Computer(){}
    Computer(long id, String name, int memory){
        super(id, name);
        this.memory = memory;
    }

    @Override
    void printInfo(){
        super.printInfo();
        System.out.println(memory);
    }
}
