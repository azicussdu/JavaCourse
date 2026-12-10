package om.introduct.javacourse.interfaces.groupB;

public class Clothes extends Product{
    String material;

    public Clothes(){}
    public Clothes(String name, double price, String material) {
        super(name, price);
        this.material = material;
    }

    @Override
    String getCategory() {
        return "CLOTHES";
    }
}
