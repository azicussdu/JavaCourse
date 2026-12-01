package om.introduct.javacourse.inheritance.groupB;

public class ProductPrinter {
    public void printProduct(Product prod){
//        prod.printInfo();
        if(prod instanceof Book book){
            System.out.println("It is a book object");
//            Book book = (Book)prod;
            System.out.println(book.author);
        } else if(prod instanceof Phone){
            System.out.println("It is a phone object");
            Phone ph = (Phone)prod;
            System.out.println(ph.memory);
        } else {
            System.out.println("SOme other product");
        }
    }
}
