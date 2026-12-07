package om.introduct.javacourse.abstraction.groupB;

public class Main {
    public static void main(String[] args) {

//        Shape sh = new Shape("yellow");

        Shape arr[] = {
                new Rectangle("grey", 4.2, 5.1),
                new Circle("red", 3.4),
                new Circle("white", 5.6),
                new Triangle("black", 1.1, 2.2, 3.3)
        };

        for(Shape sh : arr){
            System.out.println("area: " + sh.getArea());
            System.out.println("perim: " + sh.getPerimeter());
            System.out.println("-----------------------");
        }

    }
}
