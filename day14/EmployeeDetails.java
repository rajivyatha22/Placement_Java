package day14;


class Employee {
    int employeeId;
    String employeeName;
    double salary;

    void display() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Salary: " + salary);
    }

    public static void main(String[] args) {

        Employee e1 = new Employee();
        e1.employeeId = 101;
        e1.employeeName = "Arun";
        e1.salary = 25000;

        Employee e2 = new Employee();
        e2.employeeId = 102;
        e2.employeeName = "Kumar";
        e2.salary = 30000;

        e1.display();
        e2.display();
    }
}

