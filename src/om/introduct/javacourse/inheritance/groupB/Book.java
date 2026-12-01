package om.introduct.javacourse.inheritance.groupB;

public class Book extends Product {
    String author;
    int pageAmount;

    public Book(){}

    public Book(long id, String name, double price, String author, int pageAmount){
        super(id, name, price);
        this.author = author;
        this.pageAmount = pageAmount;
    }

    @Override
    void printInfo() {
        super.printInfo();
        System.out.println("Author name: " + author);
        System.out.println("Amount of pages: " + pageAmount);
    }
}
