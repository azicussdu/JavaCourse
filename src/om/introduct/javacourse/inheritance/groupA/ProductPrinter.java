package om.introduct.javacourse.inheritance.groupA;

public class ProductPrinter {
    public void printProduct(Product prod){
        if(prod instanceof Book){
            Book b = (Book)prod;
            System.out.println(b.author);
            System.out.println("--- Book product -----");
        } else if(prod instanceof Phone ph){
            System.out.println(ph.memory);
            System.out.println("--- Phone product -----");
        } else {
            System.out.println("--- Other product -----");
        }
        prod.printInfo();
    }
}
