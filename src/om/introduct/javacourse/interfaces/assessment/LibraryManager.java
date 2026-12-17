package om.introduct.javacourse.interfaces.assessment;

public class LibraryManager {
    int countHighDemand(Reservable[] items){
        int count = 0;
        for(Reservable item : items){
            if(item.isHighDemand()){
                count++;
            }
        }
        return count;
    }

    void printFineReport(Fineable[] items, int daysLate){
        double total = 0;
        for(Fineable item : items){
            System.out.println(item.getItemCode() + ": " + item.calculateFine(daysLate));
            total = total + item.calculateFine(daysLate);
        }
        System.out.println("Total: " + total);
    }
}
