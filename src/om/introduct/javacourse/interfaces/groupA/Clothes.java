package om.introduct.javacourse.interfaces.groupA;

public class Clothes extends Product implements Refundable{
    int size;
    boolean isDamaged;

    public Clothes(){}
    public Clothes(long id, double price, int size, boolean isDamaged) {
        super(id, price);
        this.size = size;
        this.isDamaged = isDamaged;
    }

    @Override
    String getCategory() {
        return "CLOTH";
    }

    @Override
    public boolean canRefund() {
        if(isDamaged){
            return true;
        } else {
            return false;
        }
    }
}
