package om.introduct.javacourse.interfaces.assessment;

public class Main {
    public static void main(String[] args) {

        Reservable[] arr = {
                new Book(),
                new Laptop(),
                new Book()
        };

        LibraryManager lm = new LibraryManager();
        lm.countHighDemand(arr);

    }
}
