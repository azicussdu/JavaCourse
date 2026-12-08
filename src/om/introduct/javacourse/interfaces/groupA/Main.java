package om.introduct.javacourse.interfaces.groupA;

public class Main {
    public static void main(String[] args) {

        Product[] products = {
                new Food(1, 10.5, 2),
                new Clothes(2, 50.5, 45, false),
                new Electronics(3, 100.5, false)
        };

        for(Product prod : products){
            System.out.println(prod.getCategory() + " " + prod.price);
        }

        for(Product prod : products){
            if(prod instanceof Discountable){
                Discountable d = (Discountable) prod;
                d.applyDiscount();
            }
        }

        for(Product prod : products){
            System.out.println(prod.getCategory() + " " + prod.price);
        }


    }
}






