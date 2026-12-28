package day14;

class Student {
    int rollNo;
    String name;
    int marks;

    void display() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
    }

    public static void main(String[] args) {
        Student s = new Student();

        s.rollNo = 101;
        s.name = "Rajiv";
        s.marks = 85;

        s.display();
    }
}



