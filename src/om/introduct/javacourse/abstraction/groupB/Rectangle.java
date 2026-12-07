package om.introduct.javacourse.abstraction.groupB;

public class Rectangle extends Shape{
    double width;
    double length;

    public Rectangle(){}
    public Rectangle(String color, double width, double length) {
        super(color);
        this.width = width;
        this.length = length;
    }

    double getArea(){
        return width * length;
    }

    double getPerimeter(){
        return 2 * (width + length);
    }
}







