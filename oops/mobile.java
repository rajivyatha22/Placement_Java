package oops;

class Mobile {

    private String brand;
    private String model;
    private double price;

    // Setter methods
    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getBrand() {
        return brand;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getModel() {
        return model;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getPrice() {
        return price;
    }
}

public class mobile {

    public static void main(String[] args) {

        Mobile m = new Mobile();

        m.setBrand("vivo");
        m.setModel("t3x");
        m.setPrice(40000);

        // Getter methods
        System.out.println("Brand: " + m.getBrand());
        System.out.println("Model: " + m.getModel());
        System.out.println("Price: " + m.getPrice());
    }
}