package om.introduct.javacourse.inheritance.groupA;

public class Main2 {
    public static void main(String[] args) {

//        Product p1 = new Book(1, "Bookname", 23.3, "Authorname", 2026);
//        Product p2 = new Phone(2, "IPhone", 100.3, "Pro 18", 512);
//
//        p1.printInfo();


        Book p1 = new Book(1, "Bookname", 23.3, "Authorname", 2026);
        Phone p2 = new Phone(2, "IPhone", 100.3, "Pro 18", 512);
        Phone p3 = new Phone(3, "Samsung", 1000.3, "Galaxy", 1024);

        ProductPrinter pp = new ProductPrinter();
        pp.printProduct(p2);

//        Product[] arr = {p1, p2, p3};
//
//        for(int i=0; i<arr.length; i++){
//            arr[i].printInfo();
//        }


    }
}







