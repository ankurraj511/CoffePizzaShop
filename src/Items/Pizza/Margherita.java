package Items.Pizza;

public class Margherita implements Pizza{

    @Override
    public String getDescriptions() {
        return "Margherita";
    }
    @Override
    public double getCost() {
        return 200;
    }
}
