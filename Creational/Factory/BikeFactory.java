package Creational.Factory;

public class BikeFactory extends VehicleFactory {

    @Override
    protected Vehicle createVehicle(String name, String engine, String modelYear) {
        return new Bike(name, engine, modelYear);
    }
}