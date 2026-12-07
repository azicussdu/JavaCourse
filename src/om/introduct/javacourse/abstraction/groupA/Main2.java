package om.introduct.javacourse.abstraction.groupA;

public class Main2 {
    public static void main(String[] args) {

        Shape shapes[] = {
                new Rectangle("red", 1.2, 2.4),
                new Circle("blue", 3.4),
                new Circle("yellow", 2.3),
        };

        for(int i=0; i<shapes.length; i++){
            System.out.println("area: " + shapes[i].getArea());
            System.out.println("perimeter: " + shapes[i].getPerimeter());
            System.out.println("-------------------");
        }

    }
}
