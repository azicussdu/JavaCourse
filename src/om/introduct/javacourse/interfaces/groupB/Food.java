package om.introduct.javacourse.interfaces.groupB;

public class Food extends Product implements Discountable{
    int daysUntilExpiry;

    public Food(){}
    public Food(String name, double price, int daysUntilExpiry) {
        super(name, price);
        this.daysUntilExpiry = daysUntilExpiry;
    }

    @Override
    public void applyDiscount(){
        if(daysUntilExpiry <= 3){
            price = price * 0.5; // 50% discount
        } else {
            price = price * 0.8; // 20% discount
        }
    }

    @Override
    String getCategory() {
        return "FOOD";
    }
}
