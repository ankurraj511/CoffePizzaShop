package Decorator.CoffeeDecorator;

import Decorator.AddOnDecorator;
import Menu.MenuItems;

public class Caramel extends AddOnDecorator {

    public Caramel(MenuItems menuItems) {
        super(menuItems);
    }

    @Override
    public String getDescriptions() {
        return super.getDescriptions() + " Caramel";
    }

    @Override
    public double getCost() {
        return super.getCost() + 70;
    }
}
