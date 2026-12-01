package om.introduct.javacourse.inheritance.groupB.tasks;

public class StoreCalculator {
    double calculateTotal(Product[] products){
        double total = 0;
        for(Product p : products){
            total = total + p.getDiscountedPrice();
        }
        return total;
    }
}
