package Creational.Factory;

public class TruckFactory extends VehicleFactory {

    @Override
    protected Vehicle createVehicle(String name, String engine, String modelYear) {
        return new Truck(name, engine, modelYear);
    }
}