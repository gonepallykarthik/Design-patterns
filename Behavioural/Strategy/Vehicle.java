package Behavioural.Strategy;

public abstract class Vehicle {
 
    DriveStrategy driveStrategy;

    public Vehicle(DriveStrategy driveStrategy) {
        this.driveStrategy = driveStrategy;
    }
    
    public abstract void drive();
    
}
