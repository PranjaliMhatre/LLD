package Product;

public class ChicagoStyleVeggiePizza extends Pizza{
    public ChicagoStyleVeggiePizza(){
        name = "Chicago style deep dish veggie Pizza";
        dough = "Extra Thick Crust";
        sauce = "Plum Tomato Sauce";
        toppings.add("Shredded Mozzarella Cheese");
        toppings.add("Bell peppers");
        toppings.add("onion");
        toppings.add("Jalapenos");
    }
    @Override
    public void cut() {
        System.out.println("Cutting the Pizza into square slices");
    }
}
