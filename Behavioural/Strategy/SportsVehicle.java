package Behavioural.Strategy;

public class SportsVehicle extends Vehicle {
    
    public SportsVehicle(DriveStrategy driveStrategy) {
        super(driveStrategy);
    }

    @Override
    public void drive() {
        this.driveStrategy.driveStrategy();
    }
    
}
