import java.util.Arrays;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) {
        System.out.println("#######Strategy Design Pattern Vehicle example#######");
        Vehicle vehicle = new Vehicle(new NormalDrive());
        vehicle.drive();

        vehicle = new SportsVehicle(new SportsDrive());
        vehicle.drive();

        vehicle = new HybridVehicle(new Edrive());
        vehicle.drive();

        vehicle = new GoodsVehicle(new NormalDrive());
        vehicle.drive();
    }
}