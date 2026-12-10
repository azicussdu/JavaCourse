package om.introduct.javacourse.interfaces.groupB;

public class InstallationService implements Discountable {
    String title;
    double cost;
    boolean weekDay;

    public InstallationService(){}
    public InstallationService(String title, double cost, boolean weekDay) {
        this.title = title;
        this.cost = cost;
        this.weekDay = weekDay;
    }

    @Override
    public void applyDiscount(){
        if(weekDay){
            cost = cost * 0.75;
        }
    }

    void printInfo(){
        System.out.println(title + " " + cost);
    }
}
