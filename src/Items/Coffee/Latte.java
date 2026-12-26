package Items.Coffee;

public class Latte implements Coffee {

    @Override
    public String getDescriptions() {
        return "Latte";
    }
    @Override
    public double getCost() {
        return 120;
    }
}
