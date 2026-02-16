package Creational.Factory;

public class Bike implements Vehicle {

    private String bikeName;
    private String engine;
    private String modelYear;

    public Bike(String bikeName, String engine, String modelYear) {
        this.bikeName = bikeName;
        this.engine = engine;
        this.modelYear = modelYear;
    }

    @Override
    public void startEngine() {
       System.out.println(this.bikeName + " with " + this.engine +" started! ");
    }

    @Override
    public void stopEngine() {
        System.out.println(this.bikeName + " with " + this.engine +" stopped! ");
    }
    
    
}
