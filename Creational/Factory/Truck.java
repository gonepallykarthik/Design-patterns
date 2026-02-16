package Creational.Factory;

public class Truck implements Vehicle{

    private String truckName;
    private String modelYear;
    private String engine;

    public Truck(String truckName, String engine, String modelYear) {
        this.truckName = truckName;
        this.engine = engine;
        this.modelYear = modelYear;
    }

    @Override
    public void startEngine() {
        System.out.println(this.truckName + " with " + this.engine +" started! ");
    }

    @Override
    public void stopEngine() {
        System.out.println(this.truckName + " with " + this.engine +" stopped! ");
    }
    
}
