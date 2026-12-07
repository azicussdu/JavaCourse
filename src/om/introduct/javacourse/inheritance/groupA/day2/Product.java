package om.introduct.javacourse.inheritance.groupA.day2;

public class Product {
    long id;
    String name;

    Product(){}
    Product(long id, String name){
        this.id = id;
        this.name = name;
    }

    void printInfo(){
        System.out.println(id + " " + name);
    }
}
