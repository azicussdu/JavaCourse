package om.introduct.javacourse.inheritance.groupA.tasks;

public class ProductChecker {
    void printProductType(Product product){
        if(product instanceof Book){
            System.out.println("Book product");
        } else if(product instanceof Phone){
            System.out.println("Phone product");
        } else if(product instanceof Laptop){
            System.out.println("Laptop product");
        } else {
            System.out.println("General product");
        }
    }
}
