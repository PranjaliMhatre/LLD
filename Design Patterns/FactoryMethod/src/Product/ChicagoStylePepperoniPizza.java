package Product;

public class ChicagoStylePepperoniPizza extends Pizza{
    public ChicagoStylePepperoniPizza(){
        name = "Chicago style deep dish Pepperoni Pizza";
        dough = "Extra Thick Crust";
        sauce = "Plum Tomato Sauce";
        toppings.add("Shredded Mozzarella Cheese");
        toppings.add("Mixed Pepperoni");
    }
    @Override
    public void cut() {
        System.out.println("Cutting the Pizza into square slices");
    }
}
