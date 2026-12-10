package om.introduct.javacourse.interfaces.groupB;

public class Clothes extends Product implements Returnable{
    String material;

    public Clothes(){}
    public Clothes(String name, double price, String material) {
        super(name, price);
        this.material = material;
    }

    @Override
    public int getReturnDays(){
        return 14;
    }


    @Override
    String getCategory() {
        return "CLOTHES";
    }
}
