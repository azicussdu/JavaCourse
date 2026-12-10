package om.introduct.javacourse.interfaces.groupB;

public class Electronics extends Product implements Discountable, Returnable{
    boolean imported;

    public Electronics(){}
    public Electronics(String name, double price, boolean imported) {
        super(name, price);
        this.imported = imported;
    }

    @Override
    public void applyDiscount(){
        price = price * 0.9;
    }

    @Override
    public int getReturnDays(){
        return 30;
    }

    @Override
    String getCategory() {
        return "ELECTRONICS";
    }
}
