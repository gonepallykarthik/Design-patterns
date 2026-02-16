package Creational.AbstractFactory;

public class CarExteriorFactory {
    
    public static CarExterior getCarExteriorFactory(String carExteriorType) {
        if (carExteriorType.equals("luxury")) {
            return new LuxuryCarExterior();
        }
        else if (carExteriorType.equals("economy")){
            return new EconomyCarExterior();
        }

        return null;
    }
}
