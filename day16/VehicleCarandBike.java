package day16;

class Vehicle {
    String brand;
    int speed;
}

class Car extends Vehicle {
    int numberOfDoors;

    void display() {
        System.out.println("Car Brand: " + brand);
        System.out.println("Speed: " + speed);
        System.out.println("Number of Doors: " + numberOfDoors);
    }
}

class Bike extends Vehicle {
    boolean helmetRequired;

    void display() {
        System.out.println("Bike Brand: " + brand);
        System.out.println("Speed: " + speed);
        System.out.println("Helmet Required: " + helmetRequired);
    }
}

public class VehicleCarandBike {

	public static void main(String[] args) {
        Car c = new Car();
        c.brand = "Toyota";
        c.speed = 120;
        c.numberOfDoors = 4;

        Bike b = new Bike();
        b.brand = "Yamaha";
        b.speed = 100;
        b.helmetRequired = true;

        c.display();
        b.display();

	}

}
