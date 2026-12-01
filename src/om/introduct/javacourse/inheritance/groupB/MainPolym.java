package om.introduct.javacourse.inheritance.groupB;

import java.util.Scanner;

public class MainPolym {
    public static void main(String[] args) {
//        Product p1 = new Book(1, "World records", 23.3, "Shamsa", 100);
//        Product p2 = new Phone(2, "Iphone", 600, "Pro 18", 512);
//        Product p3 = new Phone(3, "Samsung", 400, "Galaxy", 256);
//
//        Product[] products = {p1, p2, p3};
//
//        for(int i=0; i<products.length; i++){
//            System.out.println(products[i].price + " OMR");
//        }

        Book p1 = new Book(1, "World records", 23.3, "Shamsa", 100);
        Phone p2 = new Phone(2, "Iphone", 600, "Pro 18", 512);

        ProductPrinter pp = new ProductPrinter();
        pp.printProduct(p1);
        pp.printProduct(p2);



    }
}










