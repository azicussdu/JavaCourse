package om.introduct.javacourse.interfaces.assessment;

public interface Reservable {
    void reserve();
    int getWaitingDays();
    default boolean isHighDemand() {
        if(getWaitingDays() > 30) {
            return true;
        } else {
            return false;
        }
    }
}
