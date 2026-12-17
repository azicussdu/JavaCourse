package om.introduct.javacourse.interfaces.assessment;

public abstract class LibraryItem implements Fineable{
    String id;
    String title;

    LibraryItem() {
    }

    LibraryItem(String id, String title) {
        this.id = id;
        this.title = title;
    }

    abstract String getType();
    abstract int getLoanDays();

    void printInfo(){
        System.out.println("Item: " + id);
        System.out.println("Title: " + title);
        System.out.println("Type: " + getType());
        System.out.println("Loan days: " + getLoanDays());
    }

    public String getItemCode(){
        return "LIB-" + id;
    }
}
