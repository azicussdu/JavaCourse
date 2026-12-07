package om.introduct.javacourse.abstraction.groupB;

public class Circle extends Shape{
    double radius;

    public Circle(){}
    public Circle(String color, double radius) {
        super(color);
        this.radius = radius;
    }

    double getArea(){
        return 3.14 * radius * radius;
    }

    double getPerimeter(){
        return 2 * 3.14 * radius;
    }

}
