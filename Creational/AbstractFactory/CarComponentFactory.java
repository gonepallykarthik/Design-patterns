package Creational.AbstractFactory;

public class CarComponentFactory {
    
    public static Object getCarComponentFactory(String carComponent){
        if (carComponent.equals("Exterior")) {
            return new CarExteriorFactory();
        } else if (carComponent.equals("Interior")) {
            return new CarInteriorFactory();
        }
        
        return null;
    }
}
