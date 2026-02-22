package Behavioural.Strategy;

public class Main {
    public static void main(String[] args) {
        System.out.println("Strategy Design Pattern!");
        
        // it allows to select different algorithm at run-time 
        Vehicle v1 = new SportsVehicle(new SportDriveStrategy());
        v1.drive();

        Vehicle v2 = new OffRoadVehicle(new OffDriveStrategy());
        v2.drive();
    }
}
