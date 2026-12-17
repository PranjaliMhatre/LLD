package Product;

import java.util.ArrayList;

public abstract class Pizza {
    String name;
    String dough;
    String sauce;
    ArrayList<String> toppings = new ArrayList<>();

    public void prepare(){
        System.out.println("Preparing: " + name);
        System.out.println("Tossing dough...");
        System.out.println("Adding sauce...");
        System.out.println("Adding toppings:");
        for (String topping : toppings){
            System.out.print(topping + " ");
        }
        System.out.println();
    }

    public void bake(){
        System.out.println("Baking Pizza for 25 minutes at 180 degree C");
    }

    public void cut(){
        System.out.println("Cutting Pizza into diagonal slices");
    }

    public void box(){
        System.out.println("Place pizza in official PizzaStore box");
    }

    public String getName() {
        return name;
    }
}
