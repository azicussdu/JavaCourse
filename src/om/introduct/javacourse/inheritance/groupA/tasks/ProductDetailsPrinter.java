package om.introduct.javacourse.inheritance.groupA.tasks;

public class ProductDetailsPrinter {
    void printDetails(Product product){
        if(product instanceof Book){
            Book b = (Book)product;
            System.out.println("Book author: " + b.author + ", pages: " + b.pages);
        } else if(product instanceof Phone ph){
            System.out.println("Phone brand: " + ph.brand  + ", memory: " + ph.memory+ " GB");
        }
    }
}
