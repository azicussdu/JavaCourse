package om.introduct.javacourse.interfaces.groupB;

public interface Returnable {
    int getReturnDays(); // how many days(maximum) to return
    default boolean canReturn(int daysAfterPurchase) {
        if(daysAfterPurchase <= getReturnDays()){
            return true;
        } else {
            return false;
        }
    }
}
