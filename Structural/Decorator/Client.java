package Structural.Decorator;

public class Client {

    public static void main(String[] args) {
        BasePizza plainPizaa = new PlainPizza();
        System.out.println(plainPizaa.getDescription());
        System.out.println(plainPizaa.getCost());

        BasePizza cheesePizza = new Cheese(plainPizaa);
        System.out.println(cheesePizza.getCost());
        System.out.println(cheesePizza.getDescription());
    }
}