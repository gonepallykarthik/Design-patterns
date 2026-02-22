package Behavioural.Strategy;

public class OffRoadVehicle extends Vehicle {
    
    public OffRoadVehicle(DriveStrategy driveStrategy) {
        super(driveStrategy);
    }

    @Override
    public void drive() {
        this.driveStrategy.driveStrategy();
    }
    
}
