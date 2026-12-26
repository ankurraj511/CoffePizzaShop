package Items.Coffee;

public class Espresso implements Coffee {

    @Override
    public String getDescriptions() {
        return "Espresso";
    }
    @Override
    public double getCost() {
        return 100;
    }
}
