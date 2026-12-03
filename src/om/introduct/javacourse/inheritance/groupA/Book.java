package om.introduct.javacourse.inheritance.groupA;

public class Book extends Product {
    String author;
    int year;

    public Book(){
    }

    public Book(long id, String name, double price, String author, int year){
        super(id, name, price);
        this.author = author;
        this.year = year;
    }

    @Override
    void printInfo() {
        super.printInfo();
        System.out.println("Author name: " + author);
        System.out.println("Year: " + year);
    }
}
