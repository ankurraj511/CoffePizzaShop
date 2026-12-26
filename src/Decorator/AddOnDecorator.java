package Decorator;

import Menu.MenuItems;

public abstract class AddOnDecorator implements MenuItems {

    protected final MenuItems menuItems;

    public AddOnDecorator(MenuItems menuItems) {
        this.menuItems = menuItems;
    }

    @Override
    public String getDescriptions() {
        return menuItems.getDescriptions();
    }

    @Override
    public double getCost() {
        return menuItems.getCost();
    }



}
