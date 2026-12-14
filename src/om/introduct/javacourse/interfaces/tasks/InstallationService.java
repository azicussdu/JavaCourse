package om.introduct.javacourse.interfaces.tasks;

public class InstallationService implements Sellable{
    private double cost;

    public InstallationService(){}
    public InstallationService(double cost) {
        this.cost = cost;
    }

    @Override
    public double getFinalPrice() {
        return cost;
    }
}
