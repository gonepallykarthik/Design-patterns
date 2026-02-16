package Creational.AbstractFactory;

public class Main {
    public static void main(String[] args) {
        System.out.println("Abstract Factory Pattern! ");

        // Extract Interior 
        CarInteriorFactory carInteriorFactory = (CarInteriorFactory) CarComponentFactory.getCarComponentFactory("Interior");
        CarInterior carInterior = carInteriorFactory.getCarInteriorFactory("economy");
        carInterior.addComponent();
    
        CarExteriorFactory carExteriorFactory = (CarExteriorFactory) CarComponentFactory.getCarComponentFactory("Exterior");
        CarExterior carExterior = carExteriorFactory.getCarExteriorFactory("luxury");
        carExterior.addComponent();
    }
}
