import Creator.ChicagoPizzaStore;
import Creator.NyPizzaStore;
import Creator.PizzaStore;
import Product.NYStyleVeggiePizza;
import Product.Pizza;

public class Client {

    public static void main(String[] args) {
        PizzaStore nyPizzaStore = new NyPizzaStore();
        PizzaStore chicagoPizzaStore = new ChicagoPizzaStore();

        Pizza ethansPizza = nyPizzaStore.orderPizza("veggie") ;
        System.out.println("Ethan ordered: " + ethansPizza.getName());

        Pizza joesPizza = chicagoPizzaStore.orderPizza("cheese") ;
        System.out.println("Joe ordered: " + joesPizza.getName());
    }

}
