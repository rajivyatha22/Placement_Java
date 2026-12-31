package day15;
class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

class Employee extends Person {
    int employeeId;
    double salary;

    Employee(String name, int age, int employeeId, double salary) {
        super(name, age);
        this.employeeId = employeeId;
        this.salary = salary;
    }
}

class Manager extends Employee {
    String department;

    Manager(String name, int age, int employeeId,
            double salary, String department) {

        super(name, age, employeeId, salary);
        this.department = department;
    }
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Salary: " + salary);
        System.out.println("Department: " + department);
    }
}
 
public class PersonEmployeeManager {

	public static void main(String[] args) {
		Manager m = new Manager("Rajiv", 21, 101, 30000, "IT");

        m.display();
		// TODO Auto-generated method stub

	}

}
