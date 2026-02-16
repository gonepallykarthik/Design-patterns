package Creational.AbstractFactory;

public class CarInteriorFactory {
    
    public static CarInterior getCarInteriorFactory(String carInteriorType) {
        if (carInteriorType.equals("luxury")) {
            return new LuxuryCarInterior();
        }
        else if (carInteriorType.equals("economy")) {
            return new EconomyCarInterior();
        }

        return null;
    }
}
