package om.introduct.javacourse.interfaces.groupA;

public class Food extends Product implements Discountable{
    int expireDays;

    public Food() {}
    public Food(long id, double price, int expireDays) {
        super(id, price);
        this.expireDays = expireDays;
    }

    @Override
    public void applyDiscount(){
        if (expireDays <= 3) {
            price = price * 0.8;
        }
    }

    @Override
    String getCategory() {
        return "FOOD";
    }
}
