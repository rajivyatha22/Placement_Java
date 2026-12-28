
package oops;

class Students {
    int id;
    String name;

    // Parameterized Constructor
    Students(int i, String n) {
        id = i;
        name = n;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println();
    }
}

public class paramterconstractor {

    public static void main(String[] args) {

        Students s1 = new Students(101, "rajiv");
        Students s2 = new Students(102, "mugil");
        Students s3 = new Students(103, "gowtham");

        s1.display();
        s2.display();
        s3.display();
    }
}
