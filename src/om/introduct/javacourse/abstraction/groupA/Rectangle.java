package om.introduct.javacourse.abstraction.groupA;

public class Rectangle extends Shape{
    double width;
    double length;

    Rectangle(){}
    Rectangle(String color, double width, double length){
        super(color);
        this.length = length;
        this.width = width;
    }

    double getArea(){
        return length * width;
    }

    double getPerimeter(){
        return 2 * (width + length);
    }
}
