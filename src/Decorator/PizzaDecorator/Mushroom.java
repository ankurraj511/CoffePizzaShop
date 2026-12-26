package Decorator.PizzaDecorator;

import Decorator.AddOnDecorator;
import Menu.MenuItems;

public class Mushroom extends AddOnDecorator {

    public Mushroom(MenuItems menuItems) {
        super(menuItems);
    }

    @Override
    public String getDescriptions() {
        return super.getDescriptions() + " Mushroom";
    }

    @Override
    public double getCost() {
        return super.getCost() + 60;
    }
}
