import Creator.ChicagoPizzaStore;
import Creator.NYPizzaStore;
import Creator.PizzaStore;
import Product.Pizza;

public class Client {

    public static void main(String[] args) {
        PizzaStore nyPizzaStore = new NYPizzaStore();
        PizzaStore chicagoPizzaStore = new ChicagoPizzaStore();

        Pizza ethansPizza = nyPizzaStore.orderPizza("Clam") ;
        System.out.println("Ethan ordered: " + ethansPizza.getName());

        Pizza joesPizza = chicagoPizzaStore.orderPizza("Cheese") ;
        System.out.println("Joe ordered: " + joesPizza.getName());
    }

}
