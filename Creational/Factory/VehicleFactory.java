package Creational.Factory;

public abstract class VehicleFactory {
    
    protected abstract Vehicle createVehicle(String name, String engine, String modelYear);
}
