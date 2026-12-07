package om.introduct.javacourse.inheritance.groupB.day2;

public class Main {
    public static void main(String[] args) {
        Product arr[] = {
                new Computer(),
                new Laptop(),
                new Computer()
        };

        CalculateProductsSum cs = new CalculateProductsSum();
        cs.calculateSum(arr);
    }
}
