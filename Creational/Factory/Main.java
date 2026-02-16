package Creational.Factory;

public class Main {
    public static void main(String[] args) {
        System.out.println("Factory design pattern");

        VehicleFactory carFactory = new CarFactory();
        Vehicle car = carFactory.createVehicle("Ferrari", "V8 engine", "2026");
        car.startEngine();
        car.stopEngine();
        
        VehicleFactory bikeFactory = new BikeFactory();
        Vehicle bike = bikeFactory.createVehicle("Yamaha", "2400CC", "2024");
        bike.startEngine();
        bike.stopEngine();

        VehicleFactory truckFactory = new TruckFactory();
        Vehicle truck = truckFactory.createVehicle("Volvo", "8000CC", "2025");
        truck.startEngine();
        truck.stopEngine();
    }
}
