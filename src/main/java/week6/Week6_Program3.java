package week6;

class Employee {
    String name;
    double salary;

    Employee(String n, double s) {
        name = n;
        salary = s;
    }

    void showDetails() {
        System.out.println("Employee Name: " + name);
        System.out.println("Salary: " + salary);
    }
}

class Manager extends Employee {
    double bonus;

    Manager(String n, double s, double b) {
        super(n, s);
        bonus = b;
    }

    // Method Overriding
    void showDetails() {
        super.showDetails();
        System.out.println("Bonus: " + bonus);
    }
}

public class Week6_Program3 {
    public static void main(String[] args) {
        Employee e = new Employee("John", 50000);
        Manager m = new Manager("Sarah", 70000, 15000);

        System.out.println("Employee Details:");
        e.showDetails();

        System.out.println("\nManager Details:");
        m.showDetails();
    }
}
