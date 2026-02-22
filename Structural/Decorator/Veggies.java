package Structural.Decorator;

public class Veggies extends ToppingDecorator{

    public Veggies(BasePizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescription() {
        return pizza.getDescription() + " Added Veggies ";
    }

    @Override
    public double getCost() {
        return pizza.getCost() + 3.34;
    }
    
}
