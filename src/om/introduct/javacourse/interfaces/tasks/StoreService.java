package om.introduct.javacourse.interfaces.tasks;

public class StoreService {

    void printSellable(Sellable sellable){
        System.out.println("final price: " + sellable.getFinalPrice() + " OMR");
    }

    void printDelivery(Deliverable deliverable){
        System.out.println("deliverable price: " + deliverable.calculateDeliveryPrice() + " OMR");
    }
}
