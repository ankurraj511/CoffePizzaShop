package Decorator.CoffeeDecorator;

import Decorator.AddOnDecorator;
import Menu.MenuItems;

public class WhippedCream extends AddOnDecorator {

    public WhippedCream(MenuItems menuItems) {
        super(menuItems);
    }

    @Override
    public String getDescriptions() {
        return super.getDescriptions() + " WhippedCream";
    }

    @Override
    public double getCost() {
        return super.getCost() + 60;
    }
}
