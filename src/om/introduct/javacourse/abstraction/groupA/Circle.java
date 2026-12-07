package om.introduct.javacourse.abstraction.groupA;

public class Circle extends Shape{
    double radius;
    final double pi = 3.14;

    Circle(){}
    Circle(String color, double radius){
        super(color);
        this.radius = radius;
    }

    double getArea(){
        return pi * radius * radius;
    }

    double getPerimeter(){
        return 2 * pi * radius;
    }
}






