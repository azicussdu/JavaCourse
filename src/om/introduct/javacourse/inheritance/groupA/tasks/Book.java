package om.introduct.javacourse.inheritance.groupA.tasks;

public class Book extends Product {
    String author;
    int pages;

    public Book(){}

    public Book(long id, String name, double price, String author, int pages){
        super(id, name, price);
        this.author = author;
        this.pages = pages;
    }

    @Override
    double getDiscountedPrice(){
        return price * 0.9;
    }

    @Override
    void printInfo() {
        super.printInfo();
        System.out.println("Author name: " + author);
        System.out.println("Amount of pages: " + pages);
    }
}
