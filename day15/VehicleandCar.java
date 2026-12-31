package day15;

class Vehicle {
    String brand = "Toyota";
    int speed = 120;

    void start() {
        System.out.println("Vehicle started");
    }
}

class Car extends Vehicle {
    String model = "Innova";

    void displayCarDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed);
        System.out.println("Model: " + model);
    }
}
public class VehicleandCar {

	public static void main(String[] args) {
		Car c = new Car();

        c.start();
        c.displayCarDetails();
		// TODO Auto-generated method stub

	}

}
