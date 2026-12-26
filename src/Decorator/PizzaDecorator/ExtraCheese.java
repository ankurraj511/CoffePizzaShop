package Decorator.PizzaDecorator;

import Decorator.AddOnDecorator;
import Menu.MenuItems;

public class ExtraCheese extends AddOnDecorator {

    public ExtraCheese(MenuItems menuItems) {
        super(menuItems);
    }

    @Override
    public String getDescriptions() {
        return super.getDescriptions() + " ExtraCheese";
    }

    @Override
    public double getCost() {
        return super.getCost() + 60;
    }
}
