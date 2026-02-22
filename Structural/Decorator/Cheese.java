package Structural.Decorator;

public class Cheese extends ToppingDecorator{

    public Cheese(BasePizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescription() {
        return pizza.getDescription() + " Added Cheese ";
    }

    @Override
    public double getCost() {
        return pizza.getCost() + 2.45;
    }
    
    
}