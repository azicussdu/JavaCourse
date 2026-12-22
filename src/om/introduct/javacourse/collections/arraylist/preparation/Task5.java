package om.introduct.javacourse.collections.arraylist.preparation;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {

        // N, N - products
        // enter cat = electronics
        // show amount, and profit

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        List<Product> list = new ArrayList<>();

        for(int i=1; i<=n; i++){
            String nm = sc.next();
            String cat = sc.next();
            double prc = sc.nextDouble();
            int amn = sc.nextInt();

            Product prod = new Product(nm, cat, prc, amn);
            list.add(prod);
        }

        String targetCat = sc.next();

        int count = 0;
        double profit = 0;

        for(Product p : list){
            if(p.category.equals(targetCat)){
                count++;
                profit = profit + p.price * p.amount;
            }
        }

        System.out.println("Amount: " + count);
        System.out.println("Profit: " + profit);

    }
}
