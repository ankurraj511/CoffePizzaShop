package Decorator.CoffeeDecorator;

import Decorator.AddOnDecorator;
import Menu.MenuItems;

public class Milk extends AddOnDecorator {

    public Milk(MenuItems menuItems) {
        super(menuItems);
    }

    @Override
    public String getDescriptions() {
        return super.getDescriptions() + " Milk";
    }

    @Override
    public double getCost() {
        return super.getCost() + 40;
    }
}
