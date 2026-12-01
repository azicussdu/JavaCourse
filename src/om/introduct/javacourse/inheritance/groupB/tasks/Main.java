package om.introduct.javacourse.inheritance.groupB.tasks;

public class Main {
    public static void main(String[] args) {

        Product[] prods = {
                new Book(1L, "Clean Code", 10.0, "Robert Martin", 450),
                new Phone(2L, "iPhone 15", 100.0, "Apple", 256),
                new Laptop(3L, "MacBook Air", 200.0, "M2", 8)
        };

        StoreCalculator calculator = new StoreCalculator();
        double total = calculator.calculateTotal(prods);

    }
}
