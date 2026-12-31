package day15;

class Grandfather {
    int house = 1;

    void showHouse() {
        System.out.println("House: " + house);
    }
}

class Father extends Grandfather {
    int car = 1;

    void showCar() {
        System.out.println("Car: " + car);
    }
}
class Sons extends Father {
    int bike = 1;

    void showBike() {
        System.out.println("Bike: " + bike);
    }
}
public class GrandfatherFatherSon {
    public static void main(String[] args) {
        Sons s = new Sons();

        s.showHouse();
        s.showCar();
        s.showBike();
    }
}
