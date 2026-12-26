package Items.Pizza;

public class FarmHouse implements Pizza {

    @Override
    public String getDescriptions() {
        return "Farmhouse";
    }

    @Override
    public double getCost() {
        return 100;
    }


}
