package Decorator.PizzaDecorator;

import Decorator.AddOnDecorator;
import Menu.MenuItems;

public class Olives extends AddOnDecorator {

    public Olives(MenuItems menuItems) {
        super(menuItems);
    }

    @Override
    public String getDescriptions() {
        return super.getDescriptions() + " Olives";
    }

    @Override
    public double getCost() {
        return super.getCost() + 60;
    }
}
