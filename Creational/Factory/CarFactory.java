package Creational.Factory;

public class CarFactory extends VehicleFactory {

    @Override
    protected Vehicle createVehicle(String name, String engine, String modelYear) {
        return new Car(name, engine, modelYear);
    }
}