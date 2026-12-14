package om.introduct.javacourse.interfaces.tasks;

public class Main {
    public static void main(String[] args) {

        Deliverable p1 = new Phone("Xiaomi", 100.5, "Redmi");
        Sellable is = new InstallationService(7.5);

        StoreService ss = new StoreService();
        ss.printSellable(is);
        ss.printDelivery(p1);



    }
}




