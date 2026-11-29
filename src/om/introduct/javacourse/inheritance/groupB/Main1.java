package om.introduct.javacourse.inheritance.groupB;

public class Main1 {
    public static void main(String[] args) {
//        Book b1 = new Book(); // java decides to call Product()
//        b1.id = 1;
//        b1.name = "asdas";
//        b1.price = 20.5;
//        b1.author = "Adsad";
//        b1.pageAmount = 200;
//
//        b1.printInfo();

        Book b1 = new Book(1, "Dasdsa", 23.3, "Asasd", 22);
        b1.printInfo();

    }
}
