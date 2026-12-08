package om.introduct.javacourse.interfaces.groupA;

public class Electronics extends Product implements Discountable, Refundable{
    boolean hasWarranty;

    public Electronics() {
    }

    public Electronics(long id, double price, boolean hasWarranty) {
        super(id, price);
        this.hasWarranty = hasWarranty;
    }

    @Override
    String getCategory() {
        return "ELECTRONICS";
    }

    @Override
    public void applyDiscount() {
        if(!hasWarranty){
            price = price * 0.9;
        }
    }

    @Override
    public boolean canRefund() {
        if(hasWarranty){
            return true;
        } else {
            return false;
        }
    }
}
