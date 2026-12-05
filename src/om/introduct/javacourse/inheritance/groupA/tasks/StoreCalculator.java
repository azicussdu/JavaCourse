package om.introduct.javacourse.inheritance.groupA.tasks;

public class StoreCalculator {
    double calculateTotal(Product[] products){
        double sum = 0;

        for(Product prod : products){
            sum = sum + prod.getDiscountedPrice();
        }

        return sum;
    }
}
