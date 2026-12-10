package om.introduct.javacourse.interfaces.groupB;

public class Main {
    public static void main(String[] args) {

        Food p1 = new Food("milk", 5.5, 2);
        Food p2 = new Food("egg", 2.5, 5);
        Electronics p3 = new Electronics("microwave", 60.5, true);
        Clothes p4 = new Clothes("mittens", 2.0, "cotton");

        InstallationService s1 = new InstallationService("ac installation", 10.5, false);

        Product[] products = {p1, p2, p3, p4};

        // for-each loop
        for(Product prod : products){
            prod.printInfo();
        }

        s1.printInfo();

        System.out.println("-------------------");

        // can use interface as type for object (the same as Product)
//        Discountable pr = new Food();

        for(Product prod : products){
            if(prod instanceof Discountable){
                Discountable disc = (Discountable) prod;
                disc.applyDiscount();
            }
        }

        s1.applyDiscount();

        for(Product prod : products){
            prod.printInfo();
        }

        s1.printInfo();

        // ----------------------
        System.out.println("-------------------");

        for(Product prod : products){
            prod.printInfo();
            if(prod instanceof Returnable){
                Returnable rtn = (Returnable) prod;
                if(rtn.canReturn(20)){
                    System.out.println("Can return");
                } else {
                    System.out.println("Can not return");
                }

                System.out.println("Return days: " + rtn.getReturnDays());
            }
        }

    }
}
