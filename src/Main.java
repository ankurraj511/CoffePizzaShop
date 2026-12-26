import Decorator.CoffeeDecorator.Milk;
import Decorator.PizzaDecorator.Mushroom;
import Decorator.PizzaDecorator.Olives;
import Items.Pizza.Margherita;
import Items.Pizza.Pizza;
import Menu.MenuItems;

public class Main {

    public static void main(String[] args) {
        MenuItems margherita = new Margherita();
        margherita = new Mushroom(margherita);
        margherita = new Olives(margherita);
        margherita = new Milk(margherita);

        System.out.println("Descriptions : " + margherita.getDescriptions());
        System.out.println("Cost : " + margherita.getCost());
    }
}



