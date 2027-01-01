package day16;

class Person {
    String name;
    int age;
}

class Student extends Person {
    int rollNo;

    void display() {
        System.out.println("Student Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Roll No: " + rollNo);
    }
}

class Teacher extends Person {
    String subject;

    void display() {
        System.out.println("Teacher Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Subject: " + subject);
    }
}
public class PersonStudentandTeacher {

	public static void main(String[] args) {
        Student s = new Student();
        s.name = "Rajiv";
        s.age = 21;
        s.rollNo = 101;

        Teacher t = new Teacher();
        t.name = "mugil";
        t.age = 31;
        t.subject = "Java";

        s.display();
        t.display();

	}

}
