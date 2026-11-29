package om.introduct.javacourse.inheritance.groupB;

public class Book extends Product {
    String author;
    int pageAmount;

    public Book(){
        System.out.println("Book() was called");
    }

    public Book(long id, String name, double price, String author, int pageAmount){
        super(id, name, price);
        this.author = author;
        this.pageAmount = pageAmount;
        System.out.println("Book(1, ASdasd, 3 ... ) was called");
    }

    void printInfo() {
        super.printInfo();
        System.out.println("Author name: " + author);
        System.out.println("Amount of pages: " + pageAmount);
    }
}
