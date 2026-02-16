package Creational.Factory;

public class Car implements Vehicle {

    private String carName;
    private String engine;
    private String modelYear;

    public Car(String carName, String engine, String modelYear) {
        this.carName = carName;
        this.engine = engine;
        this.modelYear = modelYear;
    }

    @Override
    public void startEngine() {
        System.out.println(this.carName + " with " + this.engine +" started! ");
    }

    @Override
    public void stopEngine() {
    System.out.println(this.carName + " with " + this.engine +" stopped! ");
    }

}
