package om.introduct.javacourse.abstraction.groupB;

public class Triangle extends Shape{
    double a;
    double b;
    double c;

    public Triangle(String color, double a, double b, double c) {
        super(color);
        this.a = a;
        this.b = b;
        this.c = c;
    }

    double getArea(){
        return a * b * c;
    }

    double getPerimeter(){
        return a + b + c;
    }
}
