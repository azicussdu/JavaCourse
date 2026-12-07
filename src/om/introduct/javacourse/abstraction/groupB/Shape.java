package om.introduct.javacourse.abstraction.groupB;

public abstract class Shape {
    String color;

    Shape(){}
    Shape(String color){
        this.color = color;
    }

    void printInfo(){
        System.out.println("color: " + color);
    }

    abstract double getArea();

    abstract double getPerimeter();
}
