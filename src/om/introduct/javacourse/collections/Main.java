package om.introduct.javacourse.collections;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Product {
    Long id;
    String name;
    int amount;
    double price;

    Product(Long id, String name, int amount, double price) {
        this.id = id;
        this.name = name;
        this.amount = amount;
        this.price = price;
    }

    void printInfo() {
        System.out.println(id + ". " + name + " | amount: " + amount + " | price: " + price + " OMR");
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<Product> products = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            long id = sc.nextLong();
            String name = sc.next();
            int amount = sc.nextInt();
            double price = sc.nextDouble();
            products.add(new Product(id, name, amount, price));
        }
        long updateId = sc.nextLong();
//        int newAmount = sc.nextInt();
        for (Product p : products) {
            if (p.id == updateId) {
                products.remove(p);
                break;
            }
        }

        for (Product p : products) {
            System.out.println(p.id + " " + p.name);
        }
    }
}