package om.introduct.javacourse.collections.arraylist.tasks;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<Product> list = new ArrayList<>();

        for(int i=0; i<n; i++){
            long id = sc.nextLong();
            String name = sc.next();
            int amount = sc.nextInt();
            double price = sc.nextDouble();

            Product pr = new Product(id, price, amount, name);
            list.add(pr);
        }

        long prodID = sc.nextInt();
        int newAmount = sc.nextInt();

        for(Product p : list){
           if(p.id == prodID){
               p.amount = newAmount;
           }
        }

        for(Product p : list){
            System.out.println(p.id + " " + p.amount);
        }
    }
}








